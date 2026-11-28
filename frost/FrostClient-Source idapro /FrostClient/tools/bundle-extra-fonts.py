from pathlib import Path
from urllib.request import urlopen
from urllib.parse import quote
import json

root=Path('src/main/resources/assets/zenya/font')
for family,folder,filename in [('onest','onest','Onest[wght].ttf'),
                              ('figtree','figtree','Figtree[wght].ttf')]:
    base='https://raw.githubusercontent.com/google/fonts/main/ofl/'+folder+'/'
    with urlopen(base+quote(filename),timeout=30) as response:
        (root/(family+'.ttf')).write_bytes(response.read())
    with urlopen(base+'OFL.txt',timeout=30) as response:
        (root/'licenses'/(family+'-OFL.txt')).write_bytes(response.read())
    for suffix,size in [('',11),('_detail',10),('_emphasis',11.5),('_heading',13)]:
        provider={'providers':[{'type':'ttf','file':'zenya:'+family+'.ttf','shift':[0,0],
                                'size':size,'oversample':8.0,'skip':''}]}
        (root/(family+suffix+'.json')).write_text(json.dumps(provider,indent=2)+'\n')
print('Bundled Onest and Figtree fonts with licenses and four UI sizes.')
