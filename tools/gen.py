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


# ───────── ガチャ装備の見た目 ─────────
import colorsys
import json
import math

from PIL import ImageChops, ImageFilter

INK = (24, 18, 34, 255)


def rgb(c, a=255):
    return (int(c[1:3], 16), int(c[3:5], 16), int(c[5:7], 16), a)


def canvas():
    im = Image.new('RGBA', (32, 32))
    return im, ImageDraw.Draw(im)


def outline(im, color=INK):
    """絵のまわりに1ドットのふちを付ける"""
    a = im.getchannel('A').point(lambda v: 255 if v else 0)
    edge = ImageChops.subtract(a.filter(ImageFilter.MaxFilter(3)), a)
    out = im.copy()
    out.paste(Image.new('RGBA', im.size, color), (0, 0), edge)
    return out


def hilt(d, grip, guard, gem):
    d.line([4, 27, 10, 21], fill=grip, width=3)
    for i in (5, 7, 9):
        d.point((i, 31 - i), fill=INK)
    d.line([6, 17, 14, 25], fill=guard, width=3)
    d.ellipse([1, 27, 5, 31], fill=guard)
    d.rectangle([9, 20, 11, 22], fill=gem)


def blade(d, base, light, tip=(29, 2), width=5):
    d.line([11, 20, tip[0] - 2, tip[1] + 2], fill=base, width=width)
    d.polygon([(tip[0] - 4, tip[1] + 1), (tip[0] + 1, tip[1] - 1), (tip[0] - 1, tip[1] + 4)], fill=base)
    d.line([11, 19, tip[0] - 1, tip[1] + 1], fill=light)


def sword(base, light, grip, guard, gem):
    im, d = canvas()
    blade(d, rgb(base), rgb(light))
    hilt(d, rgb(grip), rgb(guard), rgb(gem))
    return im


def stone_sword():
    im = sword('#8d8d96', '#c4c4cc', '#6b4a2e', '#55555e', '#8d8d96')
    d = ImageDraw.Draw(im)
    for x, y in [(15, 17), (19, 11), (23, 9)]:
        d.line([x, y, x + 2, y + 1], fill=rgb('#4a4a52'))
    return outline(im)


def iron_sword():
    im = sword('#cfd8e6', '#f4f8ff', '#2e3f6e', '#4f78c8', '#80e0ff')
    ImageDraw.Draw(im).line([13, 19, 25, 7], fill=rgb('#7d92b8'))
    return outline(im)


def thunder():
    im, d = canvas()
    d.line([10, 21, 17, 14], fill=rgb('#2b2f4a'), width=5)
    d.polygon([(14, 16), (21, 6), (20, 11), (30, 1), (23, 13), (24, 9), (18, 18)], fill=rgb('#ffd21f'))
    d.line([16, 15, 29, 2], fill=rgb('#fffbc8'))
    hilt(d, rgb('#20243c'), rgb('#3a7bff'), rgb('#fff27a'))
    im = outline(im)
    d = ImageDraw.Draw(im)
    for seg in [[(27, 9), (30, 11), (28, 13)], [(13, 6), (16, 8), (14, 11)], [(23, 19), (26, 20), (24, 23)]]:
        d.line(seg, fill=rgb('#7fe8ff'))
    return im


def cutter():
    im, d = canvas()
    d.line([4, 28, 22, 9], fill=rgb('#2a2230'), width=3)
    for i in range(6, 15, 3):
        d.point((i, 32 - i), fill=rgb('#c02040'))
    d.polygon([(15, 6), (22, 2), (30, 10), (29, 20), (25, 15), (20, 13)], fill=rgb('#c4163c'))
    d.line([(22, 2), (30, 10), (29, 19)], fill=rgb('#ff8a9c'))
    d.polygon([(15, 14), (18, 12), (16, 19), (12, 20)], fill=rgb('#8c0c2c'))
    d.ellipse([20, 7, 23, 10], fill=rgb('#ffe0e6'))
    return outline(im)


def stamp():
    im, d = canvas()
    d.line([3, 29, 18, 14], fill=rgb('#7a4a2a'), width=3)
    d.polygon([(11, 9), (20, 1), (31, 12), (22, 21)], fill=rgb('#e8502e'))
    d.polygon([(11, 9), (20, 1), (23, 4), (14, 12)], fill=rgb('#ffa066'))
    d.polygon([(22, 21), (31, 12), (31, 16), (23, 24)], fill=rgb('#7c1f16'))
    d.line([14, 12, 23, 21], fill=rgb('#ffd04a'), width=2)
    for p in [(20, 9), (22, 11), (24, 13), (22, 7), (18, 11)]:
        d.point(p, fill=rgb('#ffe890'))
    d.ellipse([1, 27, 5, 31], fill=rgb('#ffd04a'))
    return outline(im)


def rainbow(shift):
    im, d = canvas()
    mask = Image.new('L', (32, 32))
    m = ImageDraw.Draw(mask)
    m.line([11, 20, 25, 6], fill=255, width=9)
    m.polygon([(21, 4), (31, 0), (28, 11)], fill=255)
    px, mp = im.load(), mask.load()
    for y in range(32):
        for x in range(32):
            if mp[x, y]:
                hue = ((x - y) / 44 + shift) % 1
                px[x, y] = tuple(int(v * 255) for v in colorsys.hsv_to_rgb(hue, 0.75, 1)) + (255,)
    d.line([11, 20, 29, 2], fill=rgb('#ffffff'))
    d.line([4, 27, 10, 21], fill=rgb('#3a2460'), width=3)
    d.polygon([(3, 16), (9, 18), (13, 22), (15, 28), (11, 25), (6, 20)], fill=rgb('#ffd54a'))
    d.rectangle([8, 20, 11, 23], fill=rgb('#ff4fc8'))
    d.ellipse([1, 27, 5, 31], fill=rgb('#ffd54a'))
    return outline(im)


def eraser(shift):
    im, d = canvas()
    glow = 0.5 + 0.5 * math.sin(shift * math.tau)
    d.line([11, 20, 25, 6], fill=rgb('#f06aa8'), width=8)
    d.line([11, 17, 23, 5], fill=rgb('#ffc0dc'), width=2)
    d.line([17, 14, 22, 19], fill=rgb('#2858c8'), width=1)
    d.polygon([(19, 8), (25, 2), (30, 7), (24, 13)], fill=rgb('#3a78e8'))
    d.line([20, 8, 25, 3], fill=rgb('#a8d0ff'))
    hilt(d, rgb('#1c1c28'), rgb('#4a4a60'), (255, int(120 + 130 * glow), 255, 255))
    im = outline(im)
    d = ImageDraw.Draw(im)
    offset = int(shift * 6)
    for i, (x, y) in enumerate([(28, 14), (30, 17), (25, 18), (13, 5), (10, 9), (16, 2)]):
        if (i + offset) % 3:
            d.rectangle([x, y - offset % 2, x + 1, y + 1 - offset % 2], fill=rgb('#ffd8ec'))
    return im


def bow(pull):
    im, d = canvas()
    d.line([(6, 3), (12, 3), (20, 7), (25, 12), (29, 20), (29, 26)], fill=rgb('#3a62c0'), width=3)
    d.line([(7, 2), (13, 3), (21, 7)], fill=rgb('#9cc4ff'))
    d.ellipse([19, 8, 23, 12], fill=rgb('#ffd54a'))
    corner = (17, 15)
    if pull:
        corner = [(14, 18), (12, 20), (9, 23)][pull - 1]
    d.line([(7, 4), corner, (28, 25)], fill=rgb('#e8f6ff'))
    im = outline(im)
    if pull:
        d = ImageDraw.Draw(im)
        d.line([corner, (corner[0] + 13, corner[1] - 13)], fill=rgb('#7a4a2a'), width=1)
        tip = (corner[0] + 14, corner[1] - 14)
        d.polygon([(tip[0] - 3, tip[1]), (tip[0] + 1, tip[1] - 1), (tip[0], tip[1] + 3)], fill=rgb('#80f0ff'))
    return im


def helmet_icon(main, light, dark, accent, visor=False):
    im, d = canvas()
    d.pieslice([5, 5, 26, 30], 180, 360, fill=rgb(main))
    d.rectangle([5, 17, 26, 21], fill=rgb(main))
    d.rectangle([5, 21, 9, 27], fill=rgb(dark))
    d.rectangle([22, 21, 26, 27], fill=rgb(dark))
    d.arc([7, 7, 24, 28], 190, 260, fill=rgb(light), width=2)
    d.rectangle([14, 3, 17, 14], fill=rgb(accent))
    if visor:
        d.rectangle([6, 15, 14, 21], fill=rgb(accent), outline=rgb('#202030'))
        d.rectangle([17, 15, 25, 21], fill=rgb(accent), outline=rgb('#202030'))
        d.line([8, 17, 10, 17], fill=rgb('#ffffff'))
        d.line([19, 17, 21, 17], fill=rgb('#ffffff'))
    return outline(im)


def chest_icon(main, light, dark, accent):
    im, d = canvas()
    d.polygon([(3, 6), (11, 3), (13, 7), (18, 7), (20, 3), (28, 6), (29, 15), (24, 15), (24, 28), (7, 28), (7, 15), (2, 15)], fill=rgb(main))
    d.line([(4, 7), (11, 4)], fill=rgb(light), width=2)
    d.line([(20, 4), (27, 7)], fill=rgb(light), width=2)
    d.rectangle([7, 24, 24, 28], fill=rgb(dark))
    d.line([9, 10, 9, 22], fill=rgb(light))
    d.polygon([(16, 11), (20, 15), (16, 20), (12, 15)], fill=rgb(accent))
    d.line([13, 15, 16, 12], fill=rgb('#ffffff'))
    return outline(im)


def boots_icon(main, light, dark, accent, wings=False):
    im, d = canvas()
    for x in (4, 18):
        d.rectangle([x + 2, 9, x + 8, 24], fill=rgb(main))
        d.rectangle([x, 20, x + 8, 27], fill=rgb(main))
        d.rectangle([x, 26, x + 9, 28], fill=rgb(dark))
        d.rectangle([x + 2, 9, x + 8, 11], fill=rgb(accent))
        d.line([x + 3, 12, x + 3, 19], fill=rgb(light))
    im = outline(im)
    if wings:
        d = ImageDraw.Draw(im)
        for x, s in [(5, -1), (27, 1)]:
            for i, y in enumerate((11, 15, 19)):
                d.line([x, y + 3, x + s * (4 - i), y - 2 + i], fill=rgb('#d8f8ff'), width=2)
    return im


# 名前: (主色, 明るい色, 暗い色, 差し色)
SETS = {
    'draft': ('#a9825c', '#d4b48c', '#6e5138', '#e8d8b0'),
    'clean': ('#aab8d0', '#e8f0ff', '#54668a', '#4fa8ff'),
    'light': ('#38c8d8', '#b0f8ff', '#146878', '#ffe35a'),
    'fire': ('#d8402a', '#ff9a50', '#6a1410', '#ffd040'),
    'guard': ('#3c2c6a', '#8a70d8', '#1c1238', '#ffd54a'),
    'sight': ('#2a2e48', '#6a78b8', '#141628', '#40f0c8'),
}


def layer(name, main, light, dark, accent):
    """着たときの見た目 (64x32)"""
    im = Image.new('RGBA', (64, 32))
    d = ImageDraw.Draw(im)

    def box(x1, y1, x2, y2, c):
        d.rectangle([x1, y1, x2 - 1, y2 - 1], fill=rgb(c))

    # 頭
    box(8, 0, 16, 8, main)
    box(0, 8, 32, 13, main)
    box(0, 13, 8, 16, dark)
    box(16, 13, 32, 16, dark)
    box(0, 8, 32, 9, light)
    box(11, 0, 13, 8, accent)
    box(11, 8, 13, 11, accent)
    if name == 'sight':
        box(8, 11, 16, 14, accent)
        box(11, 11, 13, 14, dark)
        box(9, 11, 10, 12, '#ffffff')
    # 胴
    box(20, 16, 28, 20, main)
    box(16, 20, 40, 32, main)
    box(16, 29, 40, 31, dark)
    box(16, 20, 40, 21, light)
    d.polygon([(24, 22), (26, 24), (24, 27), (22, 24)], fill=rgb(accent))
    box(35, 22, 37, 28, accent)
    # 腕
    box(44, 16, 48, 20, light)
    box(40, 20, 56, 25, main)
    box(40, 24, 56, 25, accent)
    # 靴
    box(8, 16, 12, 20, dark)
    box(0, 26, 16, 32, main)
    box(0, 26, 16, 27, accent)
    box(0, 30, 16, 32, dark)
    return im


os.makedirs(root + '/textures/models/armor', exist_ok=True)
os.makedirs(root + '/models/item', exist_ok=True)


def save_json(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, 'w') as f:
        json.dump(obj, f)


def item(name, image, parent='minecraft:item/generated', overrides=None):
    frames = image if isinstance(image, list) else [image]
    strip = Image.new('RGBA', (32, 32 * len(frames)))
    for i, frame in enumerate(frames):
        strip.paste(frame, (0, 32 * i))
    strip.save(f'{root}/textures/item/{name}.png')
    if len(frames) > 1:
        save_json(f'{root}/textures/item/{name}.png.mcmeta', {'animation': {'frametime': 3}})
    model = {'parent': parent, 'textures': {'layer0': f'hirechars:item/{name}'}}
    if overrides:
        model['overrides'] = overrides
    save_json(f'{root}/models/item/{name}.json', model)


HAND = 'minecraft:item/handheld'
item('stone_sword', stone_sword(), HAND)
axe = canvas()
axe[1].line([5, 28, 22, 10], fill=rgb('#6b4a2e'), width=3)
axe[1].polygon([(15, 7), (22, 3), (29, 11), (25, 17), (21, 12)], fill=rgb('#8d8d96'))
axe[1].line([(22, 3), (29, 11)], fill=rgb('#c4c4cc'))
item('stone_axe', outline(axe[0]), HAND)
item('leather_chest', chest_icon(*SETS['draft']))
item('leather_boots', boots_icon(*SETS['draft']))
item('iron_sword', iron_sword(), HAND)
item('bow', bow(0), 'minecraft:item/bow', [
    {'predicate': {'pulling': 1}, 'model': 'hirechars:item/bow_pulling_0'},
    {'predicate': {'pulling': 1, 'pull': 0.65}, 'model': 'hirechars:item/bow_pulling_1'},
    {'predicate': {'pulling': 1, 'pull': 0.9}, 'model': 'hirechars:item/bow_pulling_2'},
])
for i in range(3):
    item(f'bow_pulling_{i}', bow(i + 1), 'minecraft:item/bow')
item('iron_helmet', helmet_icon(*SETS['clean']))
item('iron_chest', chest_icon(*SETS['clean']))
item('thunder', thunder(), HAND)
item('vampire', cutter(), HAND)
item('stamp', stamp(), HAND)
item('light_boots', boots_icon(*SETS['light'], wings=True))
def fire_chest(shift):
    im = chest_icon(*SETS['fire'])
    d = ImageDraw.Draw(im)
    for i, x in enumerate((8, 12, 16, 20)):
        h = 5 + ((i + shift) % 3) * 2
        d.polygon([(x, 27), (x + 4, 27), (x + 2, 27 - h)], fill=rgb('#ff8a20'))
        d.polygon([(x + 1, 27), (x + 3, 27), (x + 2, 27 - h // 2)], fill=rgb('#ffe860'))
    return im


item('fire_layer', [fire_chest(i) for i in range(3)])
item('rainbow', [rainbow(i / 8) for i in range(8)], HAND)
item('eraser', [eraser(i / 6) for i in range(6)], HAND)
guard = chest_icon(*SETS['guard'])
gd = ImageDraw.Draw(guard)
for x1, x2 in [(1, 9), (22, 30)]:
    gd.polygon([(x1, 9), (x1 + 3, 3), (x2 - 1, 3), (x2, 10)], fill=rgb('#ffd54a'))
    gd.line([x1 + 3, 4, x2 - 3, 4], fill=rgb('#fff3b0'))
gd.line([7, 23, 24, 23], fill=rgb('#ffd54a'), width=2)
gd.line([13, 8, 16, 11], fill=rgb('#ffd54a'))
gd.line([19, 8, 16, 11], fill=rgb('#ffd54a'))
item('guard_layer', outline(guard))
item('sight', helmet_icon(*SETS['sight'], visor=True))
for name, colors in SETS.items():
    layer(name, *colors).save(f'{root}/textures/models/armor/{name}_layer_1.png')

for tag, names in {
    'swords': ['stone_sword', 'iron_sword', 'thunder', 'rainbow', 'eraser'],
    'axes': ['stone_axe', 'vampire'],
    'head_armor': ['iron_helmet', 'sight'],
    'chest_armor': ['leather_chest', 'iron_chest', 'fire_layer', 'guard_layer'],
    'foot_armor': ['leather_boots', 'light_boots'],
    'enchantable/bow': ['bow'],
    'enchantable/mace': ['stamp'],
}.items():
    save_json(f'src/main/resources/data/minecraft/tags/item/{tag}.json',
              {'replace': False, 'values': ['hirechars:' + n for n in names]})

# tools/cutin/ に画像を置くと、奥義のカットインがその画像になる
import os
for name in ['chaisu', 'ham', 'haime', 'gin', 'haise']:
    path = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'cutin', f'cutin_{name}.png')
    if os.path.exists(path):
        Image.open(path).convert('RGBA').resize((512, 512), Image.LANCZOS).save(f'{root}/textures/gui/cutin_{name}.png')

# 専用パーティクルの絵
import sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import particles
particles.make(root)
