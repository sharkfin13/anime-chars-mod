import sys,json
sys.path.insert(0,'tools'); import anim,duo_poses
m=list(anim.ALL); names=list(duo_poses.make(anim)); moves={i:v for i,v in enumerate(m)}
idx={n:28+i for i,n in enumerate(names)}
moves.update({n:m[idx[n]] for n in names})
json.dump({'moves':moves,'names':idx},open('tools/bake/moves.json','w'))
print(len(m),len(names))
