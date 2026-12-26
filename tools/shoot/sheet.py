"""撮ったスクショをキャラごとの1枚にまとめる"""
import glob, os, sys
from PIL import Image, ImageDraw
src, out = sys.argv[1], sys.argv[2]
os.makedirs(out, exist_ok=True)
W, H = 320, 180
for chara in range(5):
    rows = []
    for slot in range(4):
        files = sorted(glob.glob(f'{src}/{chara}_{slot}_*.png'))[:8]
        if files:
            rows.append(files)
    if not rows:
        continue
    sheet = Image.new('RGB', (W * 8, H * len(rows)))
    for y, files in enumerate(rows):
        for x, f in enumerate(files):
            im = Image.open(f).convert('RGB').resize((W, H))
            ImageDraw.Draw(im).text((4, 4), os.path.basename(f)[:-4], fill=(255, 255, 0))
            sheet.paste(im, (x * W, y * H))
    sheet.save(f'{out}/chara{chara}.jpg', quality=82)
