"""専用パーティクルの絵を作る (白で描いて、ゲーム内で色をつける)"""
import json, math, os, random
from PIL import Image, ImageDraw, ImageFilter

S = 128
W = (255, 255, 255, 255)


def canvas(n=S * 4):
    im = Image.new('RGBA', (n, n), (255, 255, 255, 0))
    return im, ImageDraw.Draw(im)


def small(im, n=S):
    return im.resize((n, n), Image.LANCZOS)


def ink():
    random.seed(7)
    im, d = canvas()
    pts = []
    for i in range(64):
        a = i / 64 * math.tau
        r = 120 + random.uniform(-18, 22) + (55 if i % 9 == 0 else 0)
        pts.append((256 + math.cos(a) * r, 256 + math.sin(a) * r))
    d.polygon(pts, fill=W)
    for i in range(16):
        a, r, s = random.uniform(0, math.tau), random.uniform(175, 235), random.uniform(8, 24)
        x, y = 256 + math.cos(a) * r, 256 + math.sin(a) * r
        d.ellipse([x - s, y - s, x + s, y + s], fill=W)
    return small(im)


def drop():
    im, d = canvas()
    d.polygon([(256, 60), (170, 300), (342, 300)], fill=W)
    d.ellipse([166, 230, 346, 410], fill=W)
    return small(im, 64)


def dab():
    """筆でこすった跡: 毛の筋が見える楕円"""
    random.seed(3)
    im, d = canvas()
    for k in range(46):
        y = 140 + k * 5
        half = 230 * math.sqrt(max(0, 1 - ((y - 256) / 120) ** 2))
        x0, x1 = 256 - half + random.uniform(0, 50), 256 + half - random.uniform(0, 50)
        d.line([(x0, y), (x1, y + random.uniform(-6, 6))], fill=(255, 255, 255, random.randint(150, 255)), width=random.randint(4, 8))
    return small(im)


def cursor():
    im, d = canvas()
    # 先端を真ん中に置く
    pts = [(256, 256), (256, 468), (306, 420), (342, 502), (386, 482), (350, 402), (420, 400)]
    d.polygon(pts, fill=W)
    d.line(pts + [pts[0]], fill=(20, 20, 30, 255), width=14, joint='curve')
    return small(im)


def window():
    im, d = canvas()
    d.rounded_rectangle([20, 90, 492, 422], 22, fill=(235, 238, 248, 215), outline=(70, 80, 110, 255), width=10)
    d.rounded_rectangle([20, 90, 492, 160], 22, fill=(40, 104, 232, 255))
    d.rectangle([20, 138, 492, 160], fill=(40, 104, 232, 255))
    d.rounded_rectangle([420, 102, 476, 150], 8, fill=(235, 60, 60, 255))
    for x in (1, -1):
        d.line([(448 - 14 * x, 112), (448 + 14 * x, 140)], fill=W, width=8)
    for x in (300, 360):
        d.rounded_rectangle([x, 102, x + 48, 150], 8, fill=(120, 160, 245, 255))
    for i, n in enumerate([360, 300, 390, 240]):
        d.rounded_rectangle([56, 192 + i * 52, 56 + n, 214 + i * 52], 8, fill=(120, 130, 160, 255))
    return small(im)


def gear():
    im, d = canvas()
    teeth = 10
    pts = []
    for i in range(teeth):
        for f, r in [(0.0, 190), (0.14, 244), (0.42, 244), (0.56, 190), (0.78, 186)]:
            a = (i + f) / teeth * math.tau
            pts.append((256 + math.cos(a) * r, 256 + math.sin(a) * r))
    d.polygon(pts, fill=W)
    d.ellipse([102, 102, 410, 410], fill=(175, 175, 175, 255))
    d.ellipse([130, 130, 382, 382], fill=(0, 0, 0, 0))
    for i in range(5):
        a = i / 5 * math.tau
        d.line([(256, 256), (256 + math.cos(a) * 138, 256 + math.sin(a) * 138)], fill=(215, 215, 215, 255), width=40)
    d.ellipse([190, 190, 322, 322], fill=W)
    d.ellipse([230, 230, 282, 282], fill=(90, 90, 90, 255))
    d.line(pts + [pts[0]], fill=(110, 110, 110, 255), width=10, joint='curve')
    return small(im)


def pixels(rows):
    """文字の表から8bit風の絵を作る"""
    n = len(rows)
    im = Image.new('RGBA', (n, n), (255, 255, 255, 0))
    for y, row in enumerate(rows):
        for x, c in enumerate(row):
            if c != '.':
                im.putpixel((x, y), W if c == 'o' else (60, 40, 90, 255))
    return im.resize((n * 8, n * 8), Image.NEAREST)


BITS = [
    ['.........##.', '........#oo#', '.......#ooo#', '......#ooo#.', '.....#ooo#..', '.##.#ooo#...', '.#o#ooo#....', '..#ooo#.....', '..#oo#......', '.#o##o#.....', '#o#..##.....', '##..........'],
    ['............', '..##....##..', '.#oo#..#oo#.', '#oooo##oooo#', '#oooooooooo#', '#oooooooooo#', '.#oooooooo#.', '..#oooooo#..', '...#oooo#...', '....#oo#....', '.....##.....', '............'],
    ['.....##.....', '.....##.....', '....#oo#....', '....#oo#....', '####oooo####', '#oooooooooo#', '.#oooooooo#.', '..#oooooo#..', '..#oooooo#..', '.#ooo##ooo#.', '.#o##..##o#.', '.##......##.'],
    ['....####....', '..##oooo##..', '.#oooooooo#.', '.#ooo##ooo#.', '#ooo#oo#ooo#', '#ooo#oo#ooo#', '#ooo#oo#ooo#', '#ooo#oo#ooo#', '.#ooo##ooo#.', '.#oooooooo#.', '..##oooo##..', '....####....'],
]
FONT = {'C': ['111', '100', '100', '100', '111'], 'L': ['100', '100', '100', '100', '111'], 'E': ['111', '100', '111', '100', '111'],
        'A': ['111', '101', '111', '101', '101'], 'R': ['110', '101', '110', '101', '101'], '!': ['1', '1', '1', '0', '1']}


def clear():
    im = Image.new('RGBA', (256, 256), (255, 255, 255, 0))
    d = ImageDraw.Draw(im)
    text, p = 'CLEAR!', 11
    width = sum(len(FONT[c][0]) + 1 for c in text) - 1
    cells = []
    x = (256 - width * p) // 2
    for c in text:
        for r, row in enumerate(FONT[c]):
            cells += [(x + i * p, 100 + r * p) for i, v in enumerate(row) if v == '1']
        x += (len(FONT[c][0]) + 1) * p
    for cx, cy in cells:
        d.rectangle([cx - 5, cy - 5, cx + p + 4, cy + p + 4], fill=(90, 40, 10, 255))
    for cx, cy in cells:
        d.rectangle([cx, cy, cx + p - 1, cy + p - 1], fill=W)
    return im


def radial(fn, n=64):
    im = Image.new('RGBA', (n, n))
    for y in range(n):
        for x in range(n):
            u, v = (x + 0.5) / n * 2 - 1, (y + 0.5) / n * 2 - 1
            im.putpixel((x, y), (255, 255, 255, int(255 * max(0.0, min(1.0, fn(u, v))))))
    return im


def glow():
    return radial(lambda u, v: max(0, 1 - math.hypot(u, v)) ** 1.6 * 1.25)


def spark():
    """十字のきらめき"""
    return radial(lambda u, v: max(0, 1 - abs(u) * 14) * (1 - abs(v)) + max(0, 1 - abs(v) * 14) * (1 - abs(u)) + max(0, 1 - math.hypot(u, v) * 3))


def aura(frame):
    """ゆらぐ炎の形"""
    im, d = canvas()
    pts = []
    for i in range(21):
        t = i / 20
        w = 120 * math.sin(math.pi * min(1, t * 0.82 + 0.02)) ** 0.8 * t ** 0.35
        pts.append((256 - w + math.sin(t * 9 + frame * 1.6) * 34 * (1 - t), 30 + t * 450))
    for i in range(20, -1, -1):
        t = i / 20
        w = 120 * math.sin(math.pi * min(1, t * 0.82 + 0.02)) ** 0.8 * t ** 0.35
        pts.append((256 + w + math.sin(t * 9 + frame * 1.6) * 34 * (1 - t), 30 + t * 450))
    d.polygon(pts, fill=(255, 255, 255, 190))
    d.ellipse([200, 270, 312, 430], fill=W)
    return small(im.filter(ImageFilter.GaussianBlur(9)), 64)


def ring():
    """衝撃波の輪"""
    im, d = canvas(1024)
    d.ellipse([40, 40, 984, 984], outline=(255, 255, 255, 255), width=46)
    d.ellipse([130, 130, 894, 894], outline=(255, 255, 255, 120), width=14)
    soft = im.filter(ImageFilter.GaussianBlur(26))
    soft.alpha_composite(im)
    return small(soft, 256)


def slash(frame):
    """斬撃の弧。コマが進むと先へ伸びて、後ろが消える"""
    head, tail = [(120, 0), (215, 40), (250, 150)][frame]
    im, d = canvas(1024)
    n = 40
    outer, inner = [], []
    for i in range(n + 1):
        t = i / n
        a = math.radians(-160 + tail + (head - tail) * t)
        w = 150 * math.sin(math.pi * t ** 1.6) + 4
        outer.append((512 + math.cos(a) * 450, 512 + math.sin(a) * 450))
        inner.append((512 + math.cos(a) * (450 - w), 512 + math.sin(a) * (450 - w)))
    d.polygon(outer + inner[::-1], fill=(255, 255, 255, 255))
    soft = im.filter(ImageFilter.GaussianBlur(22))
    soft.alpha_composite(im)
    return small(soft, 256)


def impact(frame):
    """当たった瞬間の星形の光"""
    random.seed(11)
    im, d = canvas()
    inner = [34, 74, 120][frame]
    pts = []
    for i in range(20):
        a = i / 20 * math.tau
        r = (250 if i % 4 == 0 else 180 + random.uniform(-30, 30)) if i % 2 == 0 else inner + 22
        pts.append((256 + math.cos(a) * r, 256 + math.sin(a) * r))
    d.polygon(pts, fill=W)
    d.ellipse([256 - inner, 256 - inner, 256 + inner, 256 + inner], fill=(255, 255, 255, 0 if frame else 255))
    return small(im)


def meteor():
    """ごつごつした隕石"""
    random.seed(5)
    im, d = canvas()
    pts = []
    for i in range(14):
        a = i / 14 * math.tau
        r = 205 + random.uniform(-35, 30)
        pts.append((256 + math.cos(a) * r, 256 + math.sin(a) * r))
    d.polygon(pts, fill=(225, 225, 225, 255))
    d.polygon([(256, 256)] + pts[1:7], fill=(160, 160, 160, 255))
    d.polygon([(256, 256)] + pts[8:13], fill=W)
    for x, y, r in [(200, 190, 34), (330, 280, 46), (230, 350, 26), (310, 160, 20)]:
        d.ellipse([x - r, y - r, x + r, y + r], fill=(130, 130, 130, 255))
        d.ellipse([x - r + 8, y - r + 8, x + r, y + r], fill=(180, 180, 180, 255))
    d.line(pts + [pts[0]], fill=(70, 70, 70, 255), width=14, joint='curve')
    return small(im)


def box():
    """ガムテープを貼った段ボール箱"""
    im, d = canvas()
    edge = (90, 60, 30, 255)
    d.polygon([(70, 160), (160, 80), (460, 80), (390, 160)], fill=(214, 170, 112, 255), outline=edge, width=8)
    d.polygon([(390, 160), (460, 80), (460, 350), (390, 440)], fill=(140, 100, 60, 255), outline=edge, width=8)
    d.rectangle([70, 160, 390, 440], fill=(184, 138, 84, 255), outline=edge, width=8)
    d.polygon([(200, 160), (290, 80), (340, 80), (250, 160)], fill=(235, 215, 160, 255))
    d.rectangle([200, 160, 250, 250], fill=(228, 206, 150, 255))
    for x in (110, 150):
        d.line([(x, 400), (x, 330)], fill=edge, width=10)
        d.line([(x - 18, 352), (x, 328), (x + 18, 352)], fill=edge, width=10)
    d.line([(280, 330), (355, 330)], fill=(200, 60, 40, 255), width=14)
    d.line([(280, 365), (340, 365)], fill=(200, 60, 40, 255), width=14)
    return small(im)


def make(root):
    os.makedirs(root + '/textures/particle', exist_ok=True)
    os.makedirs(root + '/particles', exist_ok=True)
    sets = {'ink': [ink()], 'drop': [drop()], 'dab': [dab()], 'cursor': [cursor()], 'window': [window()], 'gear': [gear()],
            'gear_flat': [gear()], 'bit': [pixels(r) for r in BITS], 'clear': [clear()], 'glow': [glow()], 'spark': [spark()],
            'aura': [aura(i) for i in range(4)],
            'ring': [ring()], 'slash': [slash(i) for i in range(3)], 'impact': [impact(i) for i in range(3)], 'meteor': [meteor()], 'box': [box()]}
    for name, frames in sets.items():
        ids = []
        for i, im in enumerate(frames):
            im.save(f'{root}/textures/particle/{name}_{i}.png')
            ids.append(f'hirechars:{name}_{i}')
        with open(f'{root}/particles/{name}.json', 'w') as f:
            json.dump({'textures': ids}, f)
