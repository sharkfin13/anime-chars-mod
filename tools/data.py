import json, os

RES = 'src/main/resources'
chars = {
    'chaisu': ('茶椅子の虹ペン', ['paper', 'emerald', 'stick']),
    'ham': ('ハムの段ボール', ['paper', 'iron_ingot', 'stick']),
    'haime': ('ハイメのゴーグル', ['paper', 'gunpowder', 'glass']),
    'gin': ('ギンの残像ピアス', ['paper', 'amethyst_shard', 'ice']),
    'haise': ('はいせのコントローラー', ['paper', 'book', 'redstone']),
}
lang = {'itemGroup.hirechars': 'HIREキャラ', 'category.hirechars': 'HIREキャラMOD', 'key.hirechars.skill1': '能力1',
        'key.hirechars.skill2': '能力2', 'key.hirechars.skill3': '能力3', 'key.hirechars.ult': '奥義'}


def write(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, indent=1)


for k, (name, items) in chars.items():
    lang['item.hirechars.emblem_' + k] = name
    write(f'{RES}/assets/hirechars/models/item/emblem_{k}.json',
          {'parent': 'minecraft:item/generated', 'textures': {'layer0': f'hirechars:item/emblem_{k}'}})
    write(f'{RES}/data/hirechars/recipe/emblem_{k}.json',
          {'type': 'minecraft:crafting_shapeless', 'ingredients': [{'item': 'minecraft:' + i} for i in items],
           'result': {'id': f'hirechars:emblem_{k}', 'count': 1}})
for code in ('ja_jp', 'en_us'):
    write(f'{RES}/assets/hirechars/lang/{code}.json', lang)
