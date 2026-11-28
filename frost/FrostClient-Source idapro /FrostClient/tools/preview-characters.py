"""Render the exact exported baked mesh/UV data for review; no game account required."""
import sys, math, json
from pathlib import Path
sys.path.insert(0, str(Path('build/asset-tools').resolve()))
from PIL import Image, ImageDraw, ImageFont
names=['brr_brr_patapim','tralalero_tralala','ballerina_cappuccina','crocodilo','lirili','chimpanzini','gusini','assassino','tripi','speed','burbaloni','frigo','bobrito']
canvas=Image.new('RGB',(1250,990),(12,19,29))
draw=ImageDraw.Draw(canvas)
font=ImageFont.truetype('C:/Windows/Fonts/segoeui.ttf',15)
for idx,name in enumerate(names):
    mesh=json.loads(Path(f'build/verification/{name}-mesh.json').read_text())
    skin=Image.open(f'src/main/resources/assets/zenya/textures/skin/{name}.png').convert('RGB')
    tile=Image.new('RGB',(250,300),(20,30,43)); pix=tile.load()
    depth=[-1e9]*(250*300)
    def project(v):
        x,y,z,u,vv=v
        a=-.43
        xx=x*math.cos(a)+z*math.sin(a)
        zz=x*math.sin(a)-z*math.cos(a)
        return (125+xx*100, 101+y*100+zz*14,zz,u,vv)
    for face in mesh:
        vertices=list(map(project,face))
        # Face lighting makes silhouette attachments easy to inspect.
        v0,v1,v2=face[:3]
        a=[v1[i]-v0[i] for i in range(3)]; b=[v2[i]-v0[i] for i in range(3)]
        n=[a[1]*b[2]-a[2]*b[1],a[2]*b[0]-a[0]*b[2],a[0]*b[1]-a[1]*b[0]]
        norm=math.sqrt(sum(t*t for t in n)) or 1
        light=.7+.3*abs((n[0]*.3-n[1]*.8-n[2]*.6)/norm)
        for ids in ((0,1,2),(0,2,3)):
            a,b,c=[vertices[i] for i in ids]
            den=(b[1]-c[1])*(a[0]-c[0])+(c[0]-b[0])*(a[1]-c[1])
            if abs(den)<1e-7: continue
            for y in range(max(0,int(min(a[1],b[1],c[1]))),min(299,math.ceil(max(a[1],b[1],c[1])))+1):
                for x in range(max(0,int(min(a[0],b[0],c[0]))),min(249,math.ceil(max(a[0],b[0],c[0])))+1):
                    wa=((b[1]-c[1])*(x+.5-c[0])+(c[0]-b[0])*(y+.5-c[1]))/den
                    wb=((c[1]-a[1])*(x+.5-c[0])+(a[0]-c[0])*(y+.5-c[1]))/den
                    wc=1-wa-wb
                    if min(wa,wb,wc)<-.001: continue
                    z=wa*a[2]+wb*b[2]+wc*c[2]
                    if z<depth[y*250+x]: continue
                    depth[y*250+x]=z
                    u=min(63,max(0,int((wa*a[3]+wb*b[3]+wc*c[3])*64)))
                    v=min(63,max(0,int((wa*a[4]+wb*b[4]+wc*c[4])*64)))
                    pix[x,y]=tuple(min(255,int(t*light)) for t in skin.getpixel((u,v)))
    ox=(idx%5)*250; oy=(idx//5)*330
    canvas.paste(tile,(ox,oy))
    label=name.replace('_',' ').title()
    draw.text((ox+125,oy+308),label,font=font,fill=(212,226,242),anchor='mm')
canvas.save('build/verification/character-roster.png')
print('Rendered thirteen baked character meshes.')
