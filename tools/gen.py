import os
from PIL import Image, ImageDraw

root = 'src/main/resources/assets/hirechars'
os.makedirs(root + '/textures/gui', exist_ok=True)
os.makedirs(root + '/textures/item', exist_ok=True)
SKIN, LINE, BLUSH = '#ffdcc4', '#2a2020', '#ff9c96'


def face(hair, eye, coat, bg):
    im = Image.new('RGBA', (32, 32), bg)
    d = ImageDraw.Draw(im)
    d.rectangle([7, 25, 24, 31], fill=coat, outline=LINE)
    d.ellipse([4, 3, 27, 24], fill=hair, outline=LINE)
    d.rectangle([8, 12, 23, 24], fill=SKIN)
    d.line([8, 25, 23, 25], fill=LINE)
    d.polygon([(8, 10), (23, 10), (23, 14), (20, 12), (17, 16), (15, 12), (11, 15), (8, 13)], fill=hair)
    for x in (10, 19):
        d.line([x, 16, x + 3, 16], fill=LINE)
        d.rectangle([x + 1, 17, x + 2, 19], fill=eye)
    d.line([9, 21, 10, 21], fill=BLUSH)
    d.line([21, 21, 22, 21], fill=BLUSH)
    d.line([15, 22, 16, 22], fill=LINE)
    return im, d


def chaisu():
    im, d = face('#8a5a3c', '#4f7a40', '#f4f4f0', '#dfe0a8')
    d.rectangle([11, 27, 20, 31], fill='#20263a')
    for i, c in enumerate(['#ff4040', '#ffe030', '#40d060', '#40b0ff']):
        d.rectangle([12 + i * 2, 28, 13 + i * 2, 29], fill=c)
    for i, c in enumerate(['#ff4040', '#ffa030', '#ffe030', '#40d060', '#40b0ff', '#b050ff']):
        d.line([20, 25 + i // 2, 31, 8 + i], fill=c)
    return im


def ham():
    im, d = face('#1c1c22', '#46689a', '#27375c', '#ff8060')
    d.polygon([(5, 1), (26, 1), (28, 13), (3, 13)], fill='#c49660', outline=LINE)
    for x in (10, 19):
        d.rectangle([x, 5, x + 3, 8], fill='#1a1410')
    d.line([15, 1, 15, 4], fill='#8a6438')
    d.line([25, 8, 22, 12], fill=LINE)
    return im


def haime():
    im, d = face('#28304a', '#3a4260', '#f6f6f6', '#ffb050')
    d.rectangle([14, 26, 17, 31], fill='#4a9090')
    d.line([5, 9, 26, 9], fill='#8a4a20')
    for x in (7, 18):
        d.rectangle([x, 6, x + 7, 11], fill='#b8e8f0', outline='#e06820')
    return im


def gin():
    im, d = face('#26242c', '#30508a', '#1e1e24', '#9ab8bc')
    right = im.crop((16, 0, 32, 32))
    px = right.load()
    swap = {(38, 36, 44): (150, 210, 228), (255, 220, 196): (206, 234, 240), (30, 30, 36): (70, 150, 180), (48, 80, 138): (150, 230, 240)}
    for y in range(32):
        for x in range(16):
            px[x, y] = swap.get(px[x, y][:3], px[x, y][:3]) + (255,)
    im.paste(right, (16, 0))
    d = ImageDraw.Draw(im)
    d.line([(17, 3), (15, 9), (17, 14), (15, 20), (17, 25), (15, 31)], fill='#e8ffff')
    d.rectangle([9, 23, 22, 27], fill='#1e1e24')
    d.rectangle([16, 23, 22, 27], fill='#4696b4')
    return im


def haise():
    im, d = face('#1c1c22', '#48789a', '#3c5890', '#a8c0c4')
    px = im.load()
    swap = {(28, 28, 34): (120, 60, 170), (255, 220, 196): (196, 160, 224), (60, 88, 144): (104, 60, 160), (72, 120, 154): (210, 110, 255)}
    for y in range(32):
        for x in range(16):
            px[x, y] = swap.get(px[x, y][:3], px[x, y][:3]) + (255,)
    for x, y in [(8, 7), (10, 5), (12, 9), (7, 11), (13, 6), (10, 28), (12, 30), (9, 23)]:
        d.point((x, y), fill='#f0c8ff')
    d.line([(17, 3), (15, 9), (17, 15), (15, 21), (17, 31)], fill='#f0c8ff')
    d.arc([8, 20, 23, 30], 0, 180, fill='#d04878', width=2)
    return im


for name, fn in [('chaisu', chaisu), ('ham', ham), ('haime', haime), ('gin', gin), ('haise', haise)]:
    im = fn()
    im.save(f'{root}/textures/item/emblem_{name}.png')
    im.resize((256, 256), Image.NEAREST).save(f'{root}/textures/gui/cutin_{name}.png')
    if name == 'haime':
        im.resize((128, 128), Image.NEAREST).save(f'{root}/icon.png')
