"""能力ごとの動き (PlayerAnimator 用)。ここから Anims.java とプレビュー用データを作る。
ra/la=腕(pitch,yaw,roll 度) re/le=ひじの曲げ rl/ll=脚 rk/lk=ひざの曲げ
t=胴(pitch,yaw,roll) tb=上半身の前かがみ h=頭(pitch,yaw) y=体の高さ(ブロック) sp=体の回転(度)
番号 = キャラ×4+スキル。20以降は ハイセのコンボ技"""
import json, math, os

def K(tick, ease='io', /, **p):
    return (tick, ease, p)

M = {}
# ── チョコ: 大きく、しなやかに ──
M[0] = [K(0),
    K(3,'out', ra=(-95,75,40), re=20, la=(20,0,-45), le=40, t=(0,55,0), tb=8, rl=(15,0,8), ll=(-25,0,-8), lk=30, y=-.1),
    K(6,'out', ra=(-100,-75,10), re=5, la=(30,0,-70), le=20, t=(0,-60,0), tb=15, rl=(-25,0,8), rk=25, ll=(20,0,-8), sp=-360),
    K(10,'io', ra=(-150,-40,35), re=15, la=(10,0,-40), le=20, t=(0,-30,0), tb=-5, rl=(-10,0,8), ll=(10,0,-8), sp=-360)]
M[1] = [K(0),
    K(4,'back', ra=(-95,-35,0), re=75, la=(-95,35,0), le=75, tb=10, rl=(-15,0,6), rk=20, ll=(15,0,-6), lk=10),
    K(10,'io', ra=(-140,30,15), re=15, la=(-55,-30,-15), le=15, t=(0,15,0), tb=-8, rl=(-10,0,10), ll=(10,0,-10)),
    K(14,'io', ra=(-140,30,15), re=15, la=(-55,-30,-15), le=15, t=(0,15,0), tb=-8, rl=(-10,0,10), ll=(10,0,-10))]
M[2] = [K(0),
    K(3,'out', la=(-100,15,0), le=10, ra=(10,0,20), re=30, t=(0,35,0), h=(0,-20)),
    K(6,'back', la=(-60,45,0), le=120, ra=(10,0,25), re=30, t=(0,-20,0), y=-.05),
    K(9,'in', la=(-50,40,0), le=120, ra=(-185,0,25), re=60, t=(0,35,0), tb=-20, rl=(15,0,0), ll=(-20,0,0), y=.15),
    K(11,'out', la=(20,0,-30), le=50, ra=(-70,-20,0), re=0, t=(0,-40,0), tb=40, rl=(-45,0,0), rk=45, ll=(35,0,0), lk=20, y=-.15),
    K(16,'io', la=(20,0,-30), le=50, ra=(-70,-20,0), re=0, t=(0,-40,0), tb=35, rl=(-45,0,0), rk=45, ll=(35,0,0), lk=20, y=-.15)]
spin = []
for i in range(7):
    a = i * 60
    spin.append(K(2+i*3,'lin', ra=(-70+35*math.sin(math.radians(a)), -20+25*math.cos(math.radians(a)), 0), re=45, la=(-20,0,-20), le=60, tb=15, rl=(-20,0,8), rk=25, ll=(15,0,-8), lk=20, y=-.12))
M[3] = [K(0)] + spin + [
    K(23,'in', ra=(20,0,30), re=90, la=(20,0,-30), le=90, tb=45, rl=(-60,0,10), rk=90, ll=(-60,0,-10), lk=90, y=-.45),
    K(27,'back', ra=(-175,0,35), re=0, la=(-175,0,-35), le=0, tb=-25, h=(-30,0), rl=(-10,0,12), rk=30, ll=(25,0,-12), lk=60, y=.6, sp=360),
    K(36,'io', ra=(-170,0,40), re=10, la=(-170,0,-40), le=10, tb=-15, h=(-25,0), rl=(0,0,12), ll=(0,0,-12), sp=360)]
# ── ハム: 重く、力強く ──
M[4] = [K(0),
    K(2,'out', ra=(45,0,25), re=100, la=(-40,0,-10), le=60, tb=40, h=(-20,0), rl=(-65,0,10), rk=100, ll=(30,0,-10), lk=65, y=-.5),
    K(3,'exp', ra=(30,0,32), re=115, la=(-95,0,-5), le=15, tb=55, h=(-30,0), rl=(50,0,6), rk=5, ll=(-30,0,-6), lk=60, y=.05),
    K(5,'out', ra=(28,0,35), re=118, la=(-105,0,-5), le=5, tb=70, h=(-48,0), rl=(58,0,6), rk=8, ll=(32,0,-6), lk=80, y=.2),
    K(12,'io', ra=(32,0,35), re=120, la=(-108,0,-5), le=5, tb=72, h=(-50,0), rl=(60,0,6), rk=10, ll=(35,0,-6), lk=85, y=.2),
    K(14,'exp', ra=(-98,0,4), re=0, la=(45,0,-30), le=80, t=(0,-45,0), tb=35, h=(-10,30), rl=(40,0,10), rk=15, ll=(-55,0,-10), lk=60, y=-.3),
    K(19,'io', ra=(-92,0,6), re=0, la=(42,0,-30), le=80, t=(0,-42,0), tb=30, h=(-8,28), rl=(40,0,10), rk=15, ll=(-55,0,-10), lk=60, y=-.3)]
# ぶん投げ: つかむ → 頭の上へ → 反って → 投げる
M[5] = [K(0),
    K(3,'out', ra=(-78,-22,0), re=20, la=(-78,22,0), le=20, tb=45, h=(-30,0), rl=(-55,0,12), rk=60, ll=(40,0,-12), lk=30, y=-.3),
    K(7,'back', ra=(-178,0,16), re=8, la=(-178,0,-16), le=8, tb=-10, h=(-25,0), rl=(-10,0,16), ll=(10,0,-16), y=.05),
    K(11,'io', ra=(-200,0,18), re=30, la=(-200,0,-18), le=30, tb=-32, h=(-30,0), rl=(30,0,12), rk=25, ll=(-40,0,-12), lk=45, y=.1),
    K(13,'exp', ra=(-72,0,12), re=0, la=(-72,0,-12), le=0, tb=62, h=(-35,0), rl=(45,0,10), rk=20, ll=(-58,0,-12), lk=65, y=-.4),
    K(21,'io', ra=(-30,0,18), re=15, la=(-30,0,-18), le=15, tb=55, h=(-30,0), rl=(45,0,10), rk=20, ll=(-58,0,-12), lk=65, y=-.4)]
# 問答無用ラッシュ: 左右の連打 → ためて渾身の一発
rush = []
for i in range(9):
    right = i % 2 == 0
    hit = dict(ra=(-96,0,6), re=0, la=(10,0,-22), le=125) if right else dict(la=(-96,0,-6), le=0, ra=(10,0,22), re=125)
    rush.append(K(3+i*3,'exp', t=(0,-34 if right else 34,0), tb=22, h=(-8,14 if right else -14), rl=(-32,0,10), rk=36, ll=(30,0,-10), lk=25, y=-.2, **hit))
M[6] = [K(0)] + rush + [
    K(30,'io', ra=(48,0,30), re=115, la=(-92,0,-8), le=10, t=(0,58,0), tb=10, h=(-6,-30), rl=(30,0,10), rk=20, ll=(-48,0,-10), lk=55, y=-.38),
    K(33,'exp', ra=(-98,0,4), re=0, la=(48,0,-30), le=85, t=(0,-55,0), tb=40, h=(-12,34), rl=(48,0,10), rk=12, ll=(-60,0,-10), lk=65, y=-.34),
    K(40,'io', ra=(-94,0,6), re=0, la=(45,0,-30), le=85, t=(0,-52,0), tb=36, h=(-10,32), rl=(48,0,10), rk=12, ll=(-60,0,-10), lk=65, y=-.34)]
M[7] = [K(0),
    K(5,'io', ra=(10,0,25), re=110, la=(10,0,-25), le=110, tb=45, h=(30,0), rl=(-55,0,18), rk=85, ll=(-55,0,-18), lk=85, y=-.5),
    K(11,'in', ra=(30,0,35), re=130, la=(30,0,-35), le=130, tb=50, h=(35,0), rl=(-60,0,20), rk=95, ll=(-60,0,-20), lk=95, y=-.55),
    K(14,'back', ra=(10,0,115), re=40, la=(10,0,-115), le=40, tb=-35, h=(-45,0), rl=(-10,0,28), rk=15, ll=(-10,0,-28), lk=15, y=.15),
    K(19,'io', ra=(5,0,125), re=50, la=(5,0,-125), le=50, tb=-30, h=(-40,8), rl=(-10,0,28), ll=(-10,0,-28)),
    K(24,'io', ra=(5,0,115), re=30, la=(5,0,-115), le=30, tb=-33, h=(-45,-8), rl=(-10,0,28), ll=(-10,0,-28)),
    K(34,'io', ra=(5,0,120), re=40, la=(5,0,-120), le=40, tb=-28, h=(-38,0), rl=(-10,0,25), ll=(-10,0,-25))]
# ── ヒレ: コミカルで大げさ ──
M[8] = [K(0),
    K(4,'out', ra=(-200,20,20), re=90, la=(-90,-10,0), le=10, t=(0,45,0), tb=-20, rl=(20,0,0), rk=20, ll=(-55,0,0), lk=50),
    K(7,'exp', ra=(-55,-45,0), re=0, la=(30,0,-40), le=50, t=(0,-50,0), tb=45, rl=(40,0,0), rk=60, ll=(-35,0,0), lk=30, y=-.15),
    K(12,'io', ra=(20,-30,0), re=20, la=(30,0,-40), le=50, t=(0,-40,0), tb=35, rl=(30,0,0), rk=40, ll=(-30,0,0), lk=25, y=-.1)]
M[9] = [K(0),
    K(3,'out', ra=(45,0,20), re=50, la=(45,0,-20), le=50, tb=35, rl=(-65,0,8), rk=100, ll=(-65,0,-8), lk=100, y=-.55),
    K(5,'exp', ra=(-185,0,8), re=0, la=(20,0,-35), le=20, tb=-12, h=(-25,0), rl=(5,0,3), ll=(20,0,-3), lk=30, y=.3),
    K(11,'io', ra=(-180,0,12), re=10, la=(0,0,-60), le=40, tb=8, rl=(-70,0,10), rk=110, ll=(-20,0,-10), lk=50, sp=360),
    K(18,'io', ra=(-150,0,35), re=20, la=(-20,0,-90), le=20, rl=(-20,0,12), rk=30, ll=(-5,0,-12), lk=20, sp=360)]
tinker = []
for i in range(5):
    a, b = (-85,-55) if i%2 else (-55,-85)
    tinker.append(K(2+i*2,'lin', ra=(a,-25,0), re=60, la=(b,25,0), le=60, tb=30, h=(30,8 if i%2 else -8), rl=(-50,0,12), rk=80, ll=(-50,0,-12), lk=80, y=-.4))
M[10] = [K(0)] + tinker + [K(13,'back', ra=(-180,0,15), re=5, la=(10,0,-45), le=100, tb=-15, h=(-20,0), rl=(-5,0,14), ll=(5,0,-14), y=.1),
    K(22,'io', ra=(-175,0,18), re=10, la=(10,0,-45), le=100, tb=-10, h=(-18,0), rl=(-5,0,14), ll=(5,0,-14))]
flail = []
for i in range(8):
    o = i % 2
    flail.append(K(16+i*3,'io', ra=(-170 if o else -40, 0, 50 if o else 20), re=20 if o else 90, la=(-40 if o else -170, 0, -20 if o else -50), le=90 if o else 20,
        tb=-15 if o else 15, t=(0,30 if o else -30,0), h=(-20,35 if o else -35), rl=(-70 if o else 25,0,12), rk=80 if o else 20, ll=(25 if o else -70,0,-12), lk=20 if o else 80, y=.2 if o else 0))
M[11] = [K(0),
    K(4,'out', ra=(-180,0,10), re=20, la=(-60,25,0), le=80, h=(25,0)),
    K(7,'in', ra=(-60,-30,0), re=20, la=(-60,25,0), le=80, tb=35, h=(35,0), y=-.15),
    K(12,'io', ra=(-60,-30,0), re=20, la=(-90,30,0), le=120, tb=20, h=(0,-40))] + flail + [
    K(46,'back', ra=(-150,0,95), re=20, la=(-150,0,-95), le=20, tb=-35, h=(-30,0), rl=(-75,0,25), rk=40, ll=(-75,0,-25), lk=40, y=.5, sp=720),
    K(52,'io', ra=(10,0,80), re=10, la=(10,0,-80), le=10, tb=-20, rl=(-60,0,22), rk=80, ll=(-60,0,-22), lk=80, y=-.4, sp=720)]
# ── ギン: 低く、速く、静かに ──
M[12] = [K(0),
    K(2,'out', ra=(60,0,25), re=10, la=(-55,45,0), le=110, tb=45, t=(0,30,0), h=(-30,0), rl=(-80,0,6), rk=110, ll=(55,0,-6), lk=40, y=-.6),
    K(7,'exp', ra=(65,0,30), re=10, la=(-55,45,0), le=110, tb=50, t=(0,35,0), h=(-30,0), rl=(-80,0,6), rk=110, ll=(60,0,-6), lk=40, y=-.6),
    K(11,'out', ra=(-110,-60,30), re=0, la=(40,0,-35), le=30, tb=20, t=(0,-55,0), rl=(-45,0,8), rk=55, ll=(35,0,-8), lk=25, y=-.25)]
seal = dict(rl=(-12,0,12), rk=20, ll=(-12,0,-12), lk=20, h=(12,0), y=-.1)
M[13] = [K(0),
    K(3,'back', ra=(-80,-40,0), re=100, la=(-95,40,0), le=95, **seal),
    K(6,'out', ra=(-105,-45,0), re=110, la=(-70,35,0), le=80, **seal),
    K(9,'out', ra=(-70,-30,0), re=75, la=(-105,45,0), le=110, **seal),
    K(13,'back', ra=(-95,-42,0), re=115, la=(-95,42,0), le=115, tb=10, **seal),
    K(18,'io', ra=(15,0,75), re=10, la=(15,0,-75), le=10, tb=-10, rl=(-8,0,16), ll=(-8,0,-16))]
reach = dict(la=(-45,45,0), le=95, rl=(-35,0,8), rk=40, ll=(25,0,-8), lk=15)
M[14] = [K(0),
    K(4,'back', ra=(-92,-5,0), re=0, t=(0,-30,0), tb=5, h=(0,0), y=-.12, **reach),
    K(9,'io', ra=(-98,-2,6), re=12, t=(0,-33,3), tb=18, h=(14,0), y=-.18, **reach),
    K(14,'io', ra=(-88,-8,-6), re=0, t=(0,-28,-3), tb=2, h=(-5,0), y=-.12, **reach),
    K(22,'io', ra=(-92,-5,0), re=0, t=(0,-30,0), tb=8, h=(0,0), y=-.12, **reach)]
slash = []
for i in range(12):
    o = i % 2
    slash.append(K(3+i*3,'exp', ra=(-150,-55,10) if o else (-20,55,35), re=10 if o else 40, la=(-20,-55,-35) if o else (-150,55,-10), le=40 if o else 10,
        t=(0,-45 if o else 45,0), tb=30 if o else 12, rl=(-55 if o else 30,0,8), rk=60 if o else 25, ll=(30 if o else -55,0,-8), lk=25 if o else 60, y=-.3, sp=(i//4)*360))
M[15] = [K(0)] + slash + [
    K(40,'out', ra=(-60,70,20), re=110, la=(-60,-70,-20), le=110, tb=40, rl=(-55,0,14), rk=80, ll=(-55,0,-14), lk=80, y=-.5, sp=1080),
    K(43,'back', ra=(20,0,95), re=0, la=(20,0,-95), le=0, tb=-15, h=(-12,0), rl=(-20,0,20), rk=20, ll=(-20,0,-20), lk=20, sp=1080),
    K(48,'io', ra=(20,0,90), re=0, la=(20,0,-90), le=0, tb=-12, h=(-10,0), rl=(-15,0,18), ll=(-15,0,-18), sp=1080)]
# ── ハイセ: 格ゲーのようにメリハリ ──
stance = dict(ra=(-45,-20,15), re=115, la=(-65,30,-10), le=100, rl=(-30,0,10), rk=40, ll=(25,0,-10), lk=30, y=-.18)
M[16] = [K(0), K(3,'back', t=(0,35,0), tb=15, **stance), K(8,'io', t=(0,30,0), tb=18, **stance), K(12,'io', t=(0,35,0), tb=15, **stance)]
# バグ: 顔を手で覆う → ノイズが走るようにカクつく → 回って指を鳴らす → 流し目で指さす
glitch = []
for i, (t, hy, hp, ty, tr) in enumerate([(8,-35,15,-18,12), (9,30,-10,22,-14), (10,-15,28,-8,6), (11,42,5,28,-18), (12,-40,-18,-24,16)]):
    glitch.append(K(t,'lin', ra=(-102+(18 if i%2 else -10),-32,0), re=128, la=(-10 if i%2 else 25, 0, -75 if i%2 else -30), le=15 if i%2 else 95,
        t=(0,ty,tr), tb=22 if i%2 else 6, h=(hp,hy), rl=(-18,0,14), rk=38 if i%2 else 20, ll=(14,0,-14), lk=14 if i%2 else 32, y=-.22 if i%2 else -.1))
M[17] = [K(0),
    K(4,'out', ra=(-105,-32,0), re=130, la=(25,0,-35), le=30, t=(0,28,0), tb=28, h=(32,-8), rl=(-28,0,12), rk=45, ll=(22,0,-12), lk=25, y=-.3),
    K(7,'io', ra=(-105,-32,0), re=130, la=(25,0,-38), le=30, t=(0,30,0), tb=30, h=(34,-8), rl=(-28,0,12), rk=45, ll=(22,0,-12), lk=25, y=-.32)] + glitch + [
    K(15,'exp', ra=(-178,0,28), re=25, la=(35,0,-55), le=10, tb=-18, h=(-24,0), rl=(-35,0,8), rk=70, ll=(8,0,-10), y=.35, sp=180),
    K(18,'out', ra=(-90,4,12), re=0, la=(30,0,-42), le=20, t=(0,-52,0), tb=6, h=(8,48), rl=(-6,0,18), ll=(12,0,-20), lk=10, y=-.08, sp=360),
    K(20,'back', ra=(-96,6,10), re=0, la=(38,20,-18), le=105, t=(0,-58,4), tb=-6, h=(-6,56), rl=(-4,0,20), ll=(14,0,-22), lk=12, y=-.08, sp=360),
    K(32,'io', ra=(-94,6,10), re=0, la=(38,20,-18), le=105, t=(0,-56,4), tb=-5, h=(-10,52), rl=(-4,0,20), ll=(14,0,-22), lk=12, y=-.08, sp=360)]
M[18] = [K(0)] + [K(2+i*2,'lin', ra=((-80 if i%2 else -65),-18,0), re=70, la=((-65 if i%2 else -80),18,0), le=70, tb=20, h=(22,0), rl=(-10,0,8), ll=(10,0,-8)) for i in range(5)] + [
    K(13,'back', ra=(-92,-8,0), re=0, la=(15,0,-35), le=100, t=(0,-30,0), tb=-5, h=(-5,0), rl=(-25,0,10), rk=20, ll=(20,0,-10)),
    K(22,'io', ra=(-95,-8,0), re=0, la=(15,0,-35), le=100, t=(0,-30,0), tb=-5, h=(-5,0), rl=(-25,0,10), rk=20, ll=(20,0,-10))]
read = dict(la=(-70,30,0), le=80, h=(35,5), rl=(-8,0,6), ll=(8,0,-6))
M[19] = [K(0),
    K(5,'io', ra=(-70,-30,0), re=80, tb=12, **read), K(9,'out', ra=(-95,-45,0), re=40, tb=12, **read),
    K(13,'io', ra=(-70,10,0), re=80, tb=12, **read), K(20,'in', ra=(-70,-40,0), re=90, tb=15, **read),
    K(26,'back', ra=(-95,-10,0), re=0, la=(15,0,-35), le=110, t=(0,-35,0), tb=-8, h=(-5,0), rl=(-30,0,12), rk=30, ll=(25,0,-12), y=-.1),
    K(56,'io', ra=(-92,-10,0), re=0, la=(15,0,-35), le=110, t=(0,-33,0), tb=-5, h=(0,0), rl=(-30,0,12), rk=30, ll=(25,0,-12), y=-.1),
    K(62,'in', ra=(30,0,25), re=100, la=(-30,20,0), le=100, t=(0,30,0), tb=35, h=(20,0), rl=(-55,0,14), rk=85, ll=(-35,0,-14), lk=70, y=-.45),
    K(68,'back', ra=(-180,0,6), re=0, la=(25,0,-30), le=70, t=(0,-20,0), tb=-18, h=(-30,0), rl=(-10,0,14), ll=(15,0,-14), y=.25),
    K(84,'io', ra=(-177,0,8), re=5, la=(25,0,-30), le=70, t=(0,-18,0), tb=-12, h=(-25,0), rl=(-10,0,14), ll=(15,0,-14))]
# 打ち上げ(アッパー)
M[20] = [K(0),
    K(2,'out', ra=(35,0,20), re=110, la=(-70,30,0), le=110, t=(0,45,0), tb=35, rl=(-55,0,10), rk=85, ll=(-20,0,-10), lk=60, y=-.5),
    K(5,'exp', ra=(-175,-10,0), re=30, la=(30,0,-30), le=100, t=(0,-35,0), tb=-22, h=(-30,0), rl=(5,0,5), ll=(-60,0,-5), lk=90, y=.55, sp=-360),
    K(11,'io', ra=(-170,-5,5), re=20, la=(30,0,-30), le=90, t=(0,-25,0), tb=-12, h=(-20,0), ll=(-30,0,-5), lk=50, y=.1, sp=-360)]
# 火の弾(両手で撃ち出す)
M[21] = [K(0),
    K(3,'out', ra=(10,30,10), re=85, la=(-35,65,0), le=75, t=(0,55,0), tb=20, rl=(25,0,10), rk=35, ll=(-35,0,-10), lk=45, y=-.3),
    K(5,'exp', ra=(-88,-18,0), re=0, la=(-88,18,0), le=0, t=(0,0,0), tb=22, rl=(35,0,10), rk=15, ll=(-45,0,-10), lk=55, y=-.25),
    K(10,'io', ra=(-105,-18,0), re=25, la=(-105,18,0), le=25, tb=-10, rl=(35,0,10), rk=15, ll=(-35,0,-10), lk=40, y=-.2)]
# 突進(肘から踏み込む)
M[22] = [K(0),
    K(2,'out', ra=(20,0,15), re=130, la=(-80,20,0), le=30, t=(0,30,0), tb=30, rl=(-20,0,6), rk=60, ll=(30,0,-6), lk=60, y=-.3),
    K(4,'exp', ra=(-85,-40,0), re=140, la=(65,0,-20), le=10, t=(0,-55,0), tb=42, h=(-20,0), rl=(-75,0,4), rk=70, ll=(65,0,-4), lk=20, y=-.35),
    K(10,'io', ra=(-85,-40,0), re=140, la=(65,0,-20), le=10, t=(0,-55,0), tb=38, h=(-20,0), rl=(-75,0,4), rk=70, ll=(65,0,-4), lk=20, y=-.35)]
# コンボ必殺(跳んで地面を叩く)
M[23] = [K(0),
    K(3,'out', ra=(20,0,30), re=90, la=(20,0,-30), le=90, tb=40, rl=(-55,0,8), rk=90, ll=(-55,0,-8), lk=90, y=-.5),
    K(8,'io', ra=(-195,0,-8), re=45, la=(-195,0,8), le=45, tb=-35, h=(-25,0), rl=(15,0,6), rk=80, ll=(-20,0,-6), lk=60, y=.9, sp=360),
    K(11,'exp', ra=(-35,-12,0), re=10, la=(-35,12,0), le=10, tb=60, h=(10,0), rl=(-75,0,14), rk=100, ll=(10,0,-14), lk=105, y=-.6, sp=360),
    K(20,'io', ra=(-35,-12,0), re=10, la=(-35,12,0), le=10, tb=55, h=(-15,0), rl=(-75,0,14), rk=100, ll=(10,0,-14), lk=105, y=-.6, sp=360),
    K(24,'io', ra=(10,0,40), re=30, la=(10,0,-40), le=30, tb=5, y=0, sp=360)]

EASE = {'io':'INOUTSINE','out':'OUTCUBIC','in':'INCUBIC','back':'OUTBACK','exp':'OUTEXPO','lin':'LINEAR'}
ARMS = {'ra':'rightArm','la':'leftArm','rl':'rightLeg','ll':'leftLeg'}
BEND = {'ra':('re',-1), 'la':('le',-1), 'rl':('rk',1), 'll':('lk',1)}

# ハム全開タックル: アッパーで打ち上げ → 回転しながら上昇 → 両腕を振りかぶる → 叩き落とす → 着地
M[24] = [K(0),
    K(2,'exp', ra=(-178,0,8), re=0, la=(35,0,-30), le=95, tb=-18, h=(-35,0), rl=(-80,0,8), rk=110, ll=(20,0,-6), lk=10, y=.2),
    K(8,'out', ra=(-180,0,18), re=5, la=(10,0,-95), le=20, tb=-10, h=(-25,0), rl=(-40,0,10), rk=70, ll=(15,0,-8), lk=30, y=.2, sp=360),
    K(12,'back', ra=(-215,0,-14), re=35, la=(-215,0,14), le=35, tb=-42, h=(-15,0), rl=(40,0,12), rk=95, ll=(25,0,-12), lk=105, y=.3, sp=360),
    K(14,'exp', ra=(-38,-10,6), re=0, la=(-38,10,-6), le=0, tb=72, h=(-40,0), rl=(-65,0,12), rk=45, ll=(35,0,-10), lk=70, y=.1, sp=360),
    K(18,'exp', ra=(-30,-6,22), re=0, la=(-30,6,-22), le=0, tb=58, h=(-42,0), rl=(-72,0,18), rk=105, ll=(38,0,-14), lk=100, y=-.6, sp=360),
    K(25,'io', ra=(-28,-6,24), re=0, la=(-28,6,-24), le=0, tb=55, h=(-40,0), rl=(-72,0,18), rk=105, ll=(38,0,-14), lk=100, y=-.6, sp=360),
    K(32,'back', ra=(-175,0,20), re=10, la=(8,0,-40), le=100, tb=-12, h=(-20,0), rl=(-10,0,16), ll=(10,0,-16), y=0, sp=360)]
# ハム全開ぶん投げ: つかむ → 3回ぶん回す → 投げる → 手をかざして見送る
M[25] = [K(0),
    K(4,'out', ra=(-82,-16,0), re=10, la=(-82,16,0), le=10, tb=35, h=(-25,0), rl=(-45,0,16), rk=55, ll=(35,0,-16), lk=30, y=-.3, sp=0),
    K(10,'lin', ra=(-92,-14,0), re=0, la=(-92,14,0), le=0, tb=-12, h=(-10,0), rl=(-20,0,24), rk=35, ll=(10,0,-24), lk=35, y=-.25, sp=360),
    K(16,'lin', ra=(-100,-14,0), re=0, la=(-100,14,0), le=0, tb=-18, h=(-12,0), rl=(20,0,24), rk=35, ll=(-30,0,-24), lk=35, y=-.25, sp=720),
    K(22,'lin', ra=(-112,-14,0), re=0, la=(-112,14,0), le=0, tb=-22, h=(-15,0), rl=(-20,0,24), rk=35, ll=(10,0,-24), lk=35, y=-.2, sp=1080),
    K(24,'exp', ra=(-150,0,10), re=0, la=(-150,0,-10), le=0, tb=48, h=(-35,0), rl=(-60,0,10), rk=45, ll=(45,0,-10), lk=30, y=-.25, sp=1080),
    K(30,'io', ra=(-140,0,14), re=10, la=(-30,0,-30), le=20, tb=30, h=(-30,0), rl=(-55,0,10), rk=45, ll=(40,0,-10), lk=30, y=-.2, sp=1080),
    K(36,'back', ra=(-150,-42,0), re=105, la=(5,0,-42), le=100, tb=-12, h=(-28,0), rl=(-18,0,10), rk=20, ll=(8,0,-10), y=0, sp=1080),
    K(46,'io', ra=(-150,-42,0), re=105, la=(5,0,-42), le=100, tb=-12, h=(-28,0), rl=(-18,0,10), rk=20, ll=(8,0,-10), y=0, sp=1080)]

def channels(frames):
    """部位の値を [tick, ease, 値(ラジアン)] の列にする"""
    used = set().union(*[f[2].keys() for f in frames])
    ch = {}
    def put(name, t, e, v): ch.setdefault(name, []).append([t, e, round(v, 4)])
    for t, e, p in frames:
        for s, part in ARMS.items():
            r = p.get(s, (0,0,0))
            for axis, v in zip(('pitch','yaw','roll'), r): put(part+'.'+axis, t, e, math.radians(v))
            key, sign = BEND[s]
            put(part+'.bend', t, e, sign*math.radians(p.get(key, 0)))
        for axis, v in zip(('pitch','yaw','roll'), p.get('t', (0,0,0))): put('torso.'+axis, t, e, math.radians(v))
        put('torso.bend', t, e, math.radians(p.get('tb', 0)))
        if 'h' in used:
            h = p.get('h', (0,0)); put('head.pitch', t, e, math.radians(h[0])); put('head.yaw', t, e, math.radians(h[1]))
        if 'y' in used: put('body.y', t, e, p.get('y', 0))
        if 'sp' in used: put('body.yaw', t, e, math.radians(p.get('sp', 0)))
    return ch

ALL = [(M[i][-1][0], channels(M[i])) for i in range(26)]

HEAD = ['package com.sharkfin.hirechars.client;', '',
        'import dev.kosmx.playerAnim.core.data.KeyframeAnimation;']
SPLIT = 12

def method(i):
    end, ch = ALL[i]
    out = ['', '    static void a%d(KeyframeAnimation.AnimationBuilder b) {' % i,
           '        b.endTick = %d;' % end, '        b.stopTick = %d;' % (end + 4)]
    for name, keys in ch.items():
        out += ['        Anims.k(b.%s, "%s");' % (name, ' '.join('%d,%s,%g' % (t, e, v) for t, e, v in keys))]
    return out + ['    }']

def java():
    out = ['package com.sharkfin.hirechars.client;', '',
           'import dev.kosmx.playerAnim.core.data.AnimationFormat;',
           'import dev.kosmx.playerAnim.core.data.KeyframeAnimation;',
           'import dev.kosmx.playerAnim.core.util.Ease;', '',
           '/** tools/anim.py から作成。直接は編集しない */', 'final class Anims {',
           '    static KeyframeAnimation build(int id) {',
           '        KeyframeAnimation.AnimationBuilder b = new KeyframeAnimation.AnimationBuilder(AnimationFormat.JSON_EMOTECRAFT);',
           '        switch (id) {']
    out += ['            case %d -> %sa%d(b);' % (i, 'Anims2.' if i >= SPLIT else '', i) for i in range(len(ALL))]
    out += ['            default -> {', '                return null;', '            }', '        }', '        return b.build();', '    }']
    for i in range(SPLIT): out += method(i)
    out += ['', '    static void k(KeyframeAnimation.StateCollection.State state, String keys) {',
            '        for (String key : keys.split(" ")) {', '            String[] v = key.split(",");',
            '            state.addKeyFrame(Integer.parseInt(v[0]), Float.parseFloat(v[2]), ease(v[1]));', '        }', '    }', '',
            '    private static Ease ease(String name) {', '        return switch (name) {']
    out += ['            case "%s" -> Ease.%s;' % kv for kv in EASE.items()]
    out += ['            default -> Ease.LINEAR;', '        };', '    }', '}', '']
    return '\n'.join(out)

def java2():
    out = HEAD + ['', '/** tools/anim.py から作成。直接は編集しない (Anims の続き) */', 'final class Anims2 {']
    for i in range(SPLIT, len(ALL)): out += method(i)
    return '\n'.join(out + ['}', ''])

if __name__ == '__main__':
    root = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..')
    base = root + '/src/client/java/com/sharkfin/hirechars/client/'
    open(base + 'Anims.java', 'w').write(java())
    open(base + 'Anims2.java', 'w').write(java2())
