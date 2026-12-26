import json, os

RES = 'src/main/resources'
lang = {'itemGroup.hirechars': 'HIREキャラ', 'category.hirechars': 'HIREキャラMOD', 'key.hirechars.skill1': '能力1',
        'key.hirechars.skill2': '能力2', 'key.hirechars.skill3': '能力3', 'key.hirechars.ult': '奥義',
        'key.hirechars.switch': 'スキル切り替え', 'key.hirechars.use': '選んだスキルを発動',
        'key.hirechars.duo': '連携奥義',
        'key.hirechars.camera': '演出カメラの切り替え'}


def write(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, indent=1)


for code in ('ja_jp', 'en_us'):
    write(f'{RES}/assets/hirechars/lang/{code}.json', lang)
