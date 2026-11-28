"""Deterministic pixel materials for the baked 64x64 player UV layout.

These original code-authored assets extend Frost's cuboid character system.
No reference photographs or third-party Minecraft skins are embedded.
"""
from pathlib import Path
import struct, zlib

OUTPUT = Path('src/main/resources/assets/zenya/textures/skin')
PALETTES = {
    'crocodilo': ('66824c', '667252', 'd7dcc5', 'e5d0a1'),
    'lirili': ('9b9d8b', '56834a', 'c8b98c', 'b5b29b'),
    'chimpanzini': ('855738', 'e7bf3c', 'f7df77', 'c29668'),
    'gusini': ('e1dfcf', '818c81', 'e4af4e', 'f6ecd5'),
    'assassino': ('d3c5aa', '242c3b', 'efe0c3', 'e3d6c2'),
    'tripi': ('d8a282', 'de8165', 'f3d4b3', 'efc5a3'),
    'speed': ('794b35', 'c72e39', '191b22', '99654b'),
    'burbaloni': ('9c7854', '765333', 'ba9c6b', 'b08b62'),
    'frigo': ('b69669', 'd3dce0', '637888', 'c3a374'),
    'bobrito': ('806344', '303c4c', '30333d', 'aa8962'),
    # Original pixel interpretations of five recognizable Fortnite silhouettes.
    # No game texture or downloaded image data is embedded.
    'peely': ('f3cf3c', 'e2b82f', '6c4d25', 'f8df61'),
    'fishstick': ('e78a38', '59a8b4', 'c9e4db', 'f3aa4f'),
    'cuddle_team_leader': ('e67aaa', 'd95891', 'f3dce8', 'fff3f7'),
    'raven': ('29243b', '201d2f', '7852a4', 'b99cdc'),
    'drift': ('eee9df', '292735', 'd7ab52', 'ef5d9b'),
}
def rgb(value): return tuple(bytes.fromhex(value))
for name, palette in PALETTES.items():
    face, body, accent, muzzle = map(rgb, palette)
    pixels = [[(*body, 255) for x in range(64)] for y in range(64)]
    def rect(x,y,w,h,color,shade=True):
        for yy in range(y,min(64,y+h)):
            for xx in range(x,min(64,x+w)):
                # Low contrast grain and face-edge shading, stable across rebuilds.
                variation = ((xx*13+yy*7)%3-1) if shade else 0
                edge = int(5 - 12 * abs((xx-x+.5)/max(1,w)-.5) - 5*(yy-y)/max(1,h)) if shade else 0
                pixels[yy][xx]=tuple(max(0,min(255,c+variation+edge)) for c in color)+(255,)
    rect(0,0,32,16,face)
    rect(32,0,32,16,accent)
    rect(0,16,16,16,muzzle)
    rect(16,16,24,16,body)
    rect(40,16,16,16,face if name=='speed' else body)
    rect(16,48,16,16,(34,38,46) if name=='speed' else body)
    rect(32,48,16,16,face if name=='speed' else body)
    # Face front is [8,8]-[16,16]. Eyes have separate pupil pixels and eyebrows.
    rect(9,10,2,1,(242,235,215),False); rect(13,10,2,1,(242,235,215),False)
    rect(10,10,1,1,(30,24,23),False); rect(13,10,1,1,(30,24,23),False)
    rect(9,9,2,1,(57,41,31),False); rect(13,9,2,1,(57,41,31),False)
    rect(11,12,2,1,muzzle,False); rect(10,14,4,1,(63,38,32),False)
    if name=='burbaloni':
        for x in range(17,39,3): rect(x,20,1,12,(92,62,37),False)
        rect(20,20,8,2,(201,183,139))
    elif name=='frigo':
        rect(20,24,10,1,(95,117,128),False)
        rect(28,21,1,2,(79,93,101),False); rect(28,27,1,4,(79,93,101),False)
        rect(0,16,16,16,muzzle); rect(16,48,16,16,muzzle)
    elif name=='bobrito':
        rect(32,8,8,4,(236,224,190),False)
        rect(23,20,2,10,(142,61,58),False)
        rect(20,20,2,8,(76,89,103)); rect(26,20,2,8,(76,89,103))
    elif name=='speed':
        rect(0,0,32,8,accent); rect(8,8,8,1,accent)
        rect(32,8,8,3,(223,227,236))
        rect(0,16,16,16,(32,36,43)); rect(4,29,4,3,(226,228,232))
        rect(20,20,8,2,(41,62,50)); rect(23,23,2,6,(245,236,210),False)
        rect(21,23,4,1,(245,236,210),False)
        rect(44,16,4,7,body); rect(36,48,4,7,body)
    elif name=='lirili':
        for x in (20,23,26): rect(x,21,1,10,(113,151,76),False)
        rect(4,29,4,3,accent); rect(20,61,4,3,accent)
    elif name=='chimpanzini':
        rect(20,20,2,11,(249,218,96)); rect(27,20,1,11,(171,127,29))
    elif name=='assassino':
        rect(8,8,8,2,(41,44,50)); rect(8,12,8,4,(41,44,50))
        rect(20,24,8,2,(132,43,43)); rect(8,0,8,8,(109,74,47))
    elif name=='crocodilo':
        for x in range(20,28,2): rect(x,22,1,8,(90,105,60),False)
    elif name=='tripi':
        for y in (22,25,28): rect(20,y,8,1,(176,87,67),False)
        rect(11,12,2,1,(108,60,64),False)
    elif name=='peely':
        rect(8,8,8,8,face); rect(10,10,1,2,(44,35,25),False); rect(14,10,1,2,(44,35,25),False)
        rect(11,14,3,1,(87,55,29),False); rect(20,20,8,12,body)
        for y in range(20,32,3): rect(20,y,8,1,(245,210,65),False)
    elif name=='fishstick':
        rect(8,8,8,8,face); rect(9,9,2,2,(247,241,212),False); rect(14,9,2,2,(247,241,212),False)
        rect(10,10,1,1,(30,32,31),False); rect(14,10,1,1,(30,32,31),False)
        rect(10,13,5,2,muzzle,False); rect(20,20,8,12,body)
        rect(22,20,4,12,(70,139,151),False); rect(44,20,4,12,face); rect(36,52,4,12,face)
    elif name=='cuddle_team_leader':
        rect(8,8,8,8,face); rect(9,10,2,2,(235,242,244),False); rect(13,10,2,2,(235,242,244),False)
        rect(10,10,1,1,(34,31,39),False); rect(14,10,1,1,(34,31,39),False)
        rect(11,13,3,2,muzzle,False); rect(22,23,4,4,(247,220,231),False)
        rect(23,24,2,2,rgb('d94f7f'),False)
    elif name=='raven':
        rect(8,8,8,8,face); rect(9,11,2,1,(188,131,245),False); rect(13,11,2,1,(188,131,245),False)
        rect(8,8,8,2,(18,17,27),False); rect(20,20,8,12,body)
        for x in (20,23,26): rect(x,20,1,5,accent,False)
    elif name=='drift':
        rect(8,8,8,8,face); rect(9,10,2,1,(238,93,155),False); rect(13,10,2,1,(238,93,155),False)
        rect(11,12,3,2,(228,181,87),False); rect(8,8,1,8,(211,165,70),False); rect(15,8,1,8,(211,165,70),False)
        rect(20,20,8,12,body); rect(20,20,8,2,(232,227,217),False); rect(22,23,4,1,(226,78,141),False)
    data=b''.join(b'\0'+bytes(c for pixel in row for c in pixel) for row in pixels)
    def chunk(tag,payload): return struct.pack('>I',len(payload))+tag+payload+struct.pack('>I',zlib.crc32(tag+payload)&0xffffffff)
    png=b'\x89PNG\r\n\x1a\n'+chunk(b'IHDR',struct.pack('>IIBBBBB',64,64,8,6,0,0,0))+chunk(b'IDAT',zlib.compress(data,9))+chunk(b'IEND',b'')
    (OUTPUT/(name+'.png')).write_bytes(png)
print(f'Created {len(PALETTES)} original player UV textures.')
