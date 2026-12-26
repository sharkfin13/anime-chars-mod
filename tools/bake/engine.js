// ───── ベクトル ─────
class V{constructor(x,y,z){this.x=x;this.y=y;this.z=z}
add(a,b,c){return typeof a==='number'?new V(this.x+a,this.y+b,this.z+c):new V(this.x+a.x,this.y+a.y,this.z+a.z)}
subtract(a){return new V(this.x-a.x,this.y-a.y,this.z-a.z)}
multiply(a,b,c){return b===undefined?new V(this.x*a,this.y*a,this.z*a):new V(this.x*a,this.y*b,this.z*c)}
length(){return Math.hypot(this.x,this.y,this.z)}
normalize(){const l=this.length()||1;return this.multiply(1/l)}
distanceTo(o){return this.subtract(o).length()}
lerp(o,t){return this.add(o.subtract(this).multiply(t))}
crossProduct(o){return new V(this.y*o.z-this.z*o.y,this.z*o.x-this.x*o.z,this.x*o.y-this.y*o.x)}}
const vec3=(x,y,z)=>new V(x,y,z), ZERO=vec3(0,0,0);
const fromPolar=(pitch,yaw)=>{const r=yaw*Math.PI/180;return vec3(-Math.sin(r),0,Math.cos(r))};
const hex=c=>'#'+c.toString(16).padStart(6,'0');
const rnd=(a=1)=>(Math.random()*2-1)*a;
// ───── パーティクル ─────
let parts=[],tasks=[],tickNo=0;
const dust=(c,s)=>({c:hex(c),size:.07*s,life:14});
const fade=(from,to,s)=>({c:hex(from),c2:hex(to),size:.07*s,life:18});
const TYPES={END_ROD:{c:'#fff8e0',size:.08,life:24},SWEEP_ATTACK:{c:'#ffffff',size:.9,life:6,shape:'sweep'},CRIT:{c:'#d8c090',size:.09,life:10},
FLAME:{c:'#ffb030',c2:'#d02000',size:.13,life:16},CLOUD:{c:'#e8e8ee',size:.22,life:16},SMOKE:{c:'#707078',size:.14,life:16},LARGE_SMOKE:{c:'#4a4a52',size:.34,life:24},
ELECTRIC_SPARK:{c:'#a0f0ff',size:.07,life:9},FIREWORK:{c:'#ffffff',size:.09,life:22,g:.004},ENCHANT:{c:'#c8a8ff',size:.08,life:22},SNOWFLAKE:{c:'#e8fbff',size:.08,life:24,g:.004},
ANGRY_VILLAGER:{c:'#ff5040',size:.24,life:18},FLASH:{c:'#ffffff',size:3,life:3},EXPLOSION_EMITTER:{c:'#f0f0f0',size:.7,life:10,boom:true},
TOTEM_OF_UNDYING:{c:'#b8ff40',c2:'#ffe040',size:.1,life:30,g:.006},HAPPY_VILLAGER:{c:'#50e050',size:.1,life:18},ITEM_SLIME:{c:'#70c050',size:.12,life:16,g:.02},
WITCH:{c:'#b040e0',size:.1,life:16},SQUID_INK:{c:'#14101c',size:.2,life:18,g:.008},POOF:{c:'#d8d8d8',size:.22,life:12}};
const fx=p=>typeof p==='string'?TYPES[p]:p;
function add(p,at,vx,vy,vz){if(parts.length<6000)parts.push({p,x:at.x,y:at.y,z:at.z,vx,vy,vz,age:0,life:p.life*(.8+Math.random()*.4)})}
function spawn(w,type,at,count,spread,speed){const p=fx(type);if(!p)return;
 if(p.boom){for(let i=0;i<22*count;i++)add(p,at.add(rnd(1.2),rnd(1.2),rnd(1.2)),0,0,0);return}
 for(let i=0;i<count;i++)add(p,at.add(rnd(spread),rnd(spread),rnd(spread)),rnd(speed),rnd(speed),rnd(speed))}
const dot=(w,e,at)=>spawn(w,e,at,1,0,0);
const IMG={},TINT={};
const LIFE={INK:14,DROP:16,DAB:12,CURSOR:3,WINDOW:3,GEAR:4,GEAR_FLAT:4,BIT:14,CLEAR:32,GLOW:9,SPARK:10,AURA:11,RING:10,SLASH:6,IMPACT:6,METEOR:2,BOX:2};let shake=0;
let sprites=[];
function tinted(k,f,color){const key=k+f+color;if(TINT[key])return TINT[key];
 let im=IMG[k+f];if(!im){im=IMG[k+f]=new Image();im.src=SPRITES[k][f]}
 if(!im.complete||!im.width)return null;const c=document.createElement('canvas');c.width=im.width;c.height=im.height;const g=c.getContext('2d');
 g.drawImage(im,0,0);g.globalCompositeOperation='multiply';g.fillStyle='#'+color.toString(16).padStart(6,'0');g.fillRect(0,0,c.width,c.height);
 g.globalCompositeOperation='destination-in';g.drawImage(im,0,0);return TINT[key]=c}
for(const k in SPRITES)SPRITES[k].forEach((u,f)=>{const im=IMG[k+f]=new Image();im.src=u});
function sprite(w,type,at,color,size,turn){const spin=type.startsWith('GEAR')?(turn<0?-.18:.18):0;
 const angle=['GEAR','GEAR_FLAT','DAB','INK','SLASH','IMPACT','METEOR','BOX'].includes(type)?turn:0;
 if(type==='IMPACT')shake=Math.max(shake,.35);if(type==='RING'&&size>=3)shake=1;
 sprites.push({type,x:at.x,y:at.y,z:at.z,color,size,angle,spin,turn,born:tickNo,life:LIFE[type]})}
function drawSprites(){for(const s of sprites){const age=tickNo-s.born;if(age>=s.life||age<0)continue;const t=age/s.life,k=s.type;
  let y=s.y,size=s.size,f=0;
  if(k==='DROP')y-=age*age*.009;if(k==='BIT'){y+=age*.05;f=((Math.trunc(s.turn)%4)+4)%4}if(k==='AURA'){y+=age*.11;size*=1-t*.6;f=Math.min(3,Math.trunc(t*4))}
  if(k==='INK')size*=Math.min(1,.5+age*.25);if(k==='GLOW')size*=1-t*.5;if(k==='SPARK')size*=Math.sin(Math.PI*Math.min(1,t+.15));
  if(k==='RING')size*=.15+.85*(1-(1-t)*(1-t));if(k==='SLASH'){size*=.85+t*.35;f=Math.min(2,Math.trunc(t*3))}if(k==='IMPACT'){size*=.5+t*.8;f=Math.min(2,Math.trunc(t*3))}
  const im=tinted(k,f,s.color);if(!im)continue;const alpha=s.life>6&&t>.6?Math.max(0,(1-t)/.4):1;const angle=s.angle+s.spin*age;
  if(k==='GEAR_FLAT'||k==='RING'){const c=Math.cos(angle),sn=Math.sin(angle);const p=[[-1,-1],[1,-1],[-1,1]].map(([u,v])=>proj(vec3(s.x+(u*c-v*sn)*size,y,s.z+(u*sn+v*c)*size)));
   if(p.some(q=>!q))continue;draws.push({z:(p[1].z+p[2].z)/2,im,flat:p,alpha})}
  else{const p=proj(vec3(s.x,y,s.z));if(p)draws.push({z:p.z,im,at:p,half:size*F/p.z,angle,alpha})}}}
function paint(d){ctx.save();ctx.globalAlpha=d.alpha;
 if(d.flat){const[a,b,c]=d.flat,n=d.im.width;ctx.transform((b.x-a.x)/n,(b.y-a.y)/n,(c.x-a.x)/n,(c.y-a.y)/n,a.x,a.y);ctx.drawImage(d.im,0,0)}
 else{ctx.translate(d.at.x,d.at.y);ctx.rotate(d.angle);ctx.drawImage(d.im,-d.half,-d.half,d.half*2,d.half*2)}ctx.restore()}
const Fx={spawn,sprite,far:sprite,dust,sound(){},soundAt(){},chip(){},
 burst(w,at,c,n,s){spawn(w,dust(c,1.5),at,n,s,.03)},
 line(w,p,a,b){const n=Math.trunc(Math.max(1,a.distanceTo(b)*3));for(let i=0;i<=n;i++)spawn(w,p,a.lerp(b,i/n),1,0,0)},
 ring(w,p,c,r){const n=Math.trunc(Math.max(12,r*14));for(let i=0;i<n;i++){const a=Math.PI*2*i/n;spawn(w,p,c.add(Math.cos(a)*r,0,Math.sin(a)*r),1,0,0)}}};
const Tasks={run(f){tasks.push({f,age:0,at:tickNo+1})},later(n,f){tasks.push({f:()=>{f();return false},age:0,at:tickNo+n})}};
// ───── 本人・的・分身 ─────
let me,foes,decoys;
const player=paint=>({pos:ZERO,vel:ZERO,yaw:0,paint,alpha:1,boxed:0,
 getPos(){return this.pos},getEyePos(){return this.pos.add(0,1.62,0)},getYaw(){return this.yaw},
 getRotationVector(){return fromPolar(0,this.yaw)},getServerWorld(){return null},isAlive(){return true},isDisconnected(){return false}});
const PAINTS=[0xFF3030,0xFFE020,0x40E040,0x30B0FF];let paintNo=0;
function foe(x,z){return{home:vec3(x,0,z),pos:vec3(x,0,z),vel:ZERO,yaw:180,hurt:0,hp:1,glow:0,float:0,stop:0,gone:false}}
function hitFoe(f,from,power=.25,up=.2){f.hurt=8;if(f.fxAt!==tickNo){f.fxAt=tickNo;impact(null,chara,f.pos.add(0,1.1,0));f.hits=(f.hits||0)+1;juiceHit([8,12,9,10,7][chara]);if(f.hits===4){J.ko=time;J.kick=.14;ko(null,chara,f.pos.add(0,.9,0))}}if(from&&power){const d=f.pos.subtract(from).multiply(1,0,1).normalize();f.vel=d.multiply(power).add(0,up,0);if(chara===1&&power>.9){f.freeze=3;f.launch=f.vel;f.vel=vec3(0,0,0)}}}
const near=(at,r)=>foes.filter(f=>!f.gone&&f.pos.add(0,.9,0).distanceTo(at)<=r+.6);
function blast(at,r){spawn(0,'EXPLOSION_EMITTER',at,1,0,0);spawn(0,'FIREWORK',at,40,.3,.25);near(at,r).forEach(f=>hitFoe(f,at,.4,.45))}
function decoy(at,ticks){decoys.push({pos:at,yaw:me.yaw,age:0,life:ticks})}
/*SHOW*/
/*SKILLS*/
// ───── 描画 ─────
var rage=false;var Skills={raging:()=>rage&&chara===1};
const cv=document.getElementById('cv'),ctx=cv.getContext('2d');
let camYaw=2.6,camPitch=.28,dist=8,speed=1,loop=true,screenOn=true,chara=0,slot=0,time=0,acc=0,poseStart=0,endAt=0;
let cam,fwd,right,up;const F=620;
function setCam(){const fk=slot===2&&chara===1?1:.5;let t=vec3(me.pos.x*fk,1.5+(slot===3?.7:0)+me.pos.y*.75,me.pos.z*fk+(fk===1?0:1));
 const yw=staged()&&D.yaw!=null?D.yaw+camYaw-2.6:camYaw,pt=staged()&&D.pitch!=null?D.pitch+camPitch-.28:camPitch,d=vec3(Math.sin(yw)*Math.cos(pt),Math.sin(pt),Math.cos(yw)*Math.cos(pt));
 if(staged())t=vec3(...(D.cam||D.O.cam||[.2,1.3,3]));cam=t.add(d.multiply(dist*(staged()?D.zoom||D.O.zoom||1.45:slot===3?1.5:1)));fwd=d.multiply(-1);right=fwd.crossProduct(vec3(0,1,0)).normalize();up=right.crossProduct(fwd)}
const dot3=(a,b)=>a.x*b.x+a.y*b.y+a.z*b.z;
function proj(v){const r=v.subtract(cam),z=dot3(r,fwd);if(z<.2)return null;return{x:427+F*dot3(r,right)/z,y:240-F*dot3(r,up)/z,z}}
let draws=[];
function quad(pts,color,alpha=1){const s=pts.map(proj);if(s.some(p=>!p))return;draws.push({z:(s[0].z+s[1].z+s[2].z+s[3].z)/4,s,color,alpha})}
const shade=(c,k)=>{const n=parseInt(c.slice(1),16);return`rgb(${(n>>16)*k|0},${((n>>8)&255)*k|0},${(n&255)*k|0})`};
const rot=(v,[p,y,r])=>{let{x,y:b,z}=v,c=Math.cos(p),s=Math.sin(p);[b,z]=[b*c-z*s,b*s+z*c];c=Math.cos(y);s=Math.sin(y);[x,z]=[x*c+z*s,-x*s+z*c];c=Math.cos(r);s=Math.sin(r);[x,b]=[x*c-b*s,x*s+b*c];return vec3(x,b,z)};
const FACES=[[[0,0,0],[1,0,0],[1,1,0],[0,1,0],1],[[1,0,1],[0,0,1],[0,1,1],[1,1,1],.6],[[0,0,1],[0,0,0],[0,1,0],[0,1,1],.75],[[1,0,0],[1,0,1],[1,1,1],[1,1,0],.75],[[0,0,1],[1,0,1],[1,0,0],[0,0,0],1.1],[[0,1,0],[1,1,0],[1,1,1],[0,1,1],.5]];
// box: モデル座標(ピクセル、yは下向き、-zが顔の向き)
function cube(tf,x,y,z,w,h,d,color,alpha=1){for(const f of FACES){const pts=f.slice(0,4).map(([i,j,k])=>tf(vec3(x+i*w,y+j*h,z+k*d)));
 const n=pts[1].subtract(pts[0]).crossProduct(pts[3].subtract(pts[0]));const out=pts[0].add(pts[2]).multiply(.5);
 const centre=tf(vec3(x+w/2,y+h/2,z+d/2));if(dot3(out.subtract(centre),cam.subtract(out))<=0)continue;
 quad(pts,shade(color,Math.min(1,f[4])),alpha)}}
function humanoid(pos,yaw,look,pose,alpha,boxed,size=1){
 const q=pose||{},g=(k)=>q[k]||0;
 const th=yaw*Math.PI/180+g('body.yaw');
 const world=v=>{let x=v.x/16*.9375*size,y=(24-v.y)/16*.9375*size+g('body.y'),z=-v.z/16*.9375*size;if(me.glide&&pos===me.pos){const c=Math.cos(1.35),n=Math.sin(1.35),yy=y-.9;y=.9+yy*c-z*n;z=yy*n+z*c}return pos.add(x*Math.cos(th)-z*Math.sin(th),y,x*Math.sin(th)+z*Math.cos(th))};
 const r3=n=>[g(n+'.pitch'),g(n+'.yaw'),g(n+'.roll')];
 const bend=(v,a,py)=>a&&v.y>py?rot(v.add(0,-py,0),[a,0,0]).add(0,py,0):v;
 // 上半身の前かがみは、腰(y=6)より上の全部を回す
 const waist=v=>rot(v.add(0,-6,0),[g('torso.bend'),0,0]).add(0,6,0);
 const limb=(px,py,n,mid,upper)=>v=>{let u=rot(bend(v,g(n+'.bend'),mid),r3(n)).add(px,py,0);return world(upper?waist(u):u)};
 const head=v=>world(waist(rot(v,[g('head.pitch'),g('head.yaw'),0])));
 const body=v=>{let u=rot(v,r3('torso'));return world(u.y<6?waist(u):u)};
 const ra=limb(-5,2,'rightArm',4,true),la=limb(5,2,'leftArm',4,true),rl=limb(-1.9,12,'rightLeg',6,false),ll=limb(1.9,12,'leftLeg',6,false);
 const c=(t,x,y,z,w,h,d,col)=>{const m=t===body?6:t===ra||t===la?4:t===rl||t===ll?6:null;if(m!==null&&y<m&&y+h>m){cube(t,x,y,z,w,m-y,d,col,alpha);cube(t,x,m,z,w,y+h-m,d,col,alpha)}else cube(t,x,y,z,w,h,d,col,alpha)};
 look(c,{head,body,ra,la,rl,ll});
 if(boxed){c(head,-6,-10,-6,12,11,12,'#b08850');c(head,-1,-10.2,-6.1,2,11,.2,'#d8c090')}
}
function base(c,t,{skin='#f0c8a0',shirt,arm=shirt,legs='#33334a',shoe='#222228'}){
 c(t.body,-4,0,-2,8,12,4,shirt);
 c(t.ra,-3,-2,-2,4,9,4,arm);c(t.ra,-3,7,-2,4,3,4,skin);c(t.la,-1,-2,-2,4,9,4,arm);c(t.la,-1,7,-2,4,3,4,skin);
 for(const l of[t.rl,t.ll]){c(l,-2,0,-2,4,10,4,legs);c(l,-2,10,-2,4,2,4,shoe)}
 c(t.head,-4,-8,-4,8,8,8,skin);}
function face(c,t,eye){c(t.head,-3,-4,-4.1,2,1,.1,eye);c(t.head,1,-4,-4.1,2,1,.1,eye)}
function hair(c,t,col){c(t.head,-4.4,-8.6,-4.4,8.8,2.6,8.8,col);c(t.head,-4.4,-6,0,8.8,5,4.4,col)}
const LOOKS=[
 (c,t)=>{base(c,t,{shirt:'#e8e0d8'});face(c,t,'#30a050');hair(c,t,'#8a5a32');c(t.body,-3.5,3,-2.3,7,9,.3,'#5a4a42');['#ff3030','#ffe020','#40e040','#30b0ff'].forEach((k,i)=>c(t.body,-2.6+(i%2)*3,5+(i>>1)*3,-2.5,2,2,.2,k))},
 (c,t)=>{base(c,t,{shirt:'#23305c',legs:'#1c2444'});face(c,t,'#3080ff');hair(c,t,'#18181c');c(t.head,-5.2,-11,-5.2,10.4,6,10.4,'#b08850');c(t.head,-1,-11.2,-5.3,2,6,.1,'#d8c090')},
 (c,t)=>{base(c,t,{shirt:'#eef0f4',arm:'#eef0f4'});face(c,t,'#303040');hair(c,t,'#1c2250');c(t.head,-4.5,-7,-4.6,9,2,.6,'#402818');c(t.head,-3.2,-7.3,-4.9,2.6,2.6,.4,'#ff9020');c(t.head,.6,-7.3,-4.9,2.6,2.6,.4,'#ff9020')},
 (c,t)=>{base(c,t,{shirt:'#1a1a22',legs:'#14141a'});face(c,t,'#60d8ff');c(t.head,-4.4,-8.6,-4.4,4.4,8,8.8,'#18181c');c(t.head,0,-8.6,-4.4,4.4,8,8.8,'#a0e8ff');c(t.head,-4,-6,-4.2,8,6,.1,'#f0c8a0');face(c,t,'#3090d0');c(t.body,0,0,-2.2,4.1,12,4.4,'#60b8e0')},
 (c,t)=>{base(c,t,{shirt:'#2a2438'});face(c,t,'#8050c0');hair(c,t,'#201c28');c(t.body,-1.5,6,-2.6,3,2,.4,'#c070ff');c(t.head,-5.4,-5,-1.5,1.2,3,3,'#c070ff');c(t.head,4.2,-5,-1.5,1.2,3,3,'#c070ff');c(t.head,-4.6,-8.9,-.8,9.2,1,1.6,'#8050c0');c(t.body,-4.2,1,-2.2,1,2,.2,'#c070ff');c(t.body,-4.2,5,-2.2,1,2,.2,'#c070ff')}];
const zombie=(c,t)=>{base(c,t,{skin:'#5a9a50',shirt:'#3a8a90',arm:'#5a9a50',legs:'#3a3a80'});face(c,t,'#102010')};
let poseId=null;
const EASE={lin:t=>t,io:t=>-(Math.cos(Math.PI*t)-1)/2,out:t=>1-(1-t)**3,in:t=>t**3,exp:t=>t>=1?1:1-2**(-10*t),back:t=>1+2.70158*(t-1)**3+1.70158*(t-1)**2};
function poseNow(id=poseId??chara*4+slot,st=poseStart){const [end,ch]=MOVES[id],t=(time-st)*20;if(t<0||t>=end+4)return null;
 const out={};for(const n in ch){const k=ch[n];let v;if(t>=end){v=k[k.length-1][2];if(n==='body.yaw')v=0;v*=1-(t-end)/4}
  else{let i=1;while(i<k.length-1&&k[i][0]<t)i++;const a=k[i-1],b=k[i],u=Math.max(0,Math.min(1,(t-a[0])/(b[0]-a[0])));v=a[2]+(b[2]-a[2])*EASE[a[1]](u)}out[n]=v}
 return out}
function draw(){
 setCam();ctx.setTransform(1,0,0,1,0,0);if(J.kick>.004){const z=1+J.kick;ctx.translate(cv.width/2,cv.height/2);ctx.scale(z,z);ctx.translate(-cv.width/2,-cv.height/2);J.kick*=.82}if(shake>.02){ctx.translate(Math.sin(time*47)*shake*9,Math.sin(time*61)*shake*7);shake*=.86}draws=[];
 const g=ctx.createLinearGradient(0,0,0,480);g.addColorStop(0,'#2a3560');g.addColorStop(1,'#5a6a90');ctx.fillStyle=g;ctx.fillRect(0,0,854,480);
 const floor=[];for(let x=-12;x<12;x++)for(let z=-10;z<14;z++){const s=[[x,z],[x+1,z],[x+1,z+1],[x,z+1]].map(([a,b])=>proj(vec3(a,0,b)));if(s.some(p=>!p))continue;
  ctx.fillStyle=(x+z)&1?'#3f6b3a':'#46753f';ctx.beginPath();s.forEach((p,i)=>i?ctx.lineTo(p.x,p.y):ctx.moveTo(p.x,p.y));ctx.fill()}
 if(me.alpha>0)humanoid(me.pos,me.yaw,LOOKS[chara],poseNow(),me.alpha,me.boxed>0);
 foes.forEach(f=>{if(!f.gone)humanoid(f.pos,f.yaw,(c,t)=>{zombie(c,t);if(f.hurt>0)c(t.body,-4.2,0,-2.2,8.4,12,4.4,'#e04040')},null,1,false,f.scale)});
 if(staged())duoDraw3d();
 decoys.forEach(d=>humanoid(d.pos,d.yaw,LOOKS[chara],null,.5,false));
 foes.forEach(f=>{if(f.glow>0&&!f.gone){const p=proj(f.pos.add(0,2.3,0));if(p)draws.push({z:p.z,glow:p})}});
 for(const q of parts){const s=proj(vec3(q.x,q.y,q.z));if(s)draws.push({z:s.z,s0:s,q})}
 if(drop){drop.age++;const y=.45+Math.max(0,Math.sin(Math.min(drop.age,16)/16*3.14))*1.1,h=drop.pos.add(0,y,0);const a=proj(h),b=proj(h.add(0,.5,0));if(a&&b)draws.push({z:a.z,item:{a,s:a.y-b.y,c:drop.color}})}
 drawSprites();
 draws.sort((a,b)=>b.z-a.z);
 for(const d of draws){
  if(d.im){paint(d);continue}
  if(d.item){const{a,s,c}=d.item;ctx.globalAlpha=1;ctx.save();ctx.translate(a.x,a.y);ctx.rotate(.78);ctx.fillStyle='#'+c.toString(16).padStart(6,'0');ctx.fillRect(-s*.1,-s*.7,s*.2,s);ctx.fillStyle='#5a3a20';ctx.fillRect(-s*.3,s*.3,s*.6,s*.12);ctx.fillRect(-s*.07,s*.42,s*.14,s*.3);ctx.restore();continue}
  if(d.s){ctx.globalAlpha=d.alpha;ctx.fillStyle=d.color;ctx.beginPath();d.s.forEach((p,i)=>i?ctx.lineTo(p.x,p.y):ctx.moveTo(p.x,p.y));ctx.fill()}
  else if(d.glow){ctx.globalAlpha=1;ctx.fillStyle='#ffffa0';ctx.fillText('◆発光',d.glow.x-14,d.glow.y)}
  else{const{q,s0}=d,p=q.p,k=q.age/q.life,size=Math.max(1.5,p.size*F/d.z);ctx.globalAlpha=Math.max(0,1-k*k);ctx.fillStyle=p.c2&&k>.45?p.c2:p.c;
   if(p.shape==='sweep'){ctx.strokeStyle=p.c;ctx.lineWidth=size/8;ctx.beginPath();ctx.arc(s0.x,s0.y,size/2,-.6,2.2);ctx.stroke()}
   else ctx.fillRect(s0.x-size/2,s0.y-size/2,size,size)}}
 ctx.globalAlpha=1;
 if(staged()){if(screenOn)duoOverlay()}else if(screenOn){ctx.save();ctx.scale(2,2);screenFx(chara*4+slot,(time-poseStart)*1000);ctx.restore()}
}
function tick(){tickNo++;
 const due=tasks;tasks=[];for(const t of due){if(t.at>tickNo){tasks.push(t);continue}if(t.f(t.age++)!==false){t.at=tickNo+1;tasks.push(t)}}
 me.pos=me.pos.add(me.vel);me.vel=me.vel.multiply(.91,.98,.91).add(0,-.08,0);if(me.pos.y<=0){me.pos=vec3(me.pos.x,0,me.pos.z);me.vel=vec3(me.vel.x*.6,0,me.vel.z*.6)}
 if(me.boxed>0)me.boxed--;
 for(const f of foes){if(f.hurt>0)f.hurt--;if(f.glow>0)f.glow--;if(f.stop>0){f.stop--;continue}
  if(f.freeze>0){if(--f.freeze===0){f.vel=f.launch;smashOff(null,f.pos.add(0,.9,0))}continue}f.pos=f.pos.add(f.vel);f.vel=f.vel.multiply(.85,.98,.85);if(f.float>0){f.float--;f.vel=vec3(0,.08,0)}else f.vel=f.vel.add(0,-.08,0);
  if(f.pos.y<=0){f.pos=vec3(f.pos.x,0,f.pos.z);f.vel=vec3(f.vel.x,0,f.vel.z)}}
 for(const d of decoys){d.age++;if(d.age%3==0)spawn(0,dust(0x60D8FF,1.5),d.pos.add(0,1,0),2,.3,.02);if(d.age==d.life)spawn(0,'POOF',d.pos.add(0,1,0),15,.3,.05)}
 decoys=decoys.filter(d=>d.age<d.life);
 for(const q of parts){q.x+=q.vx;q.y+=q.vy;q.z+=q.vz;q.vx*=.92;q.vy=q.vy*.92-(q.p.g||0);q.vz*=.92;q.age++}
 parts=parts.filter(q=>q.age<q.life);
}
function staged(){return true}
function start(){drop=null;J={combo:0,total:0,last:-99,pops:[],ko:-99,kick:0};poseId=null;if(typeof me!=='undefined'&&me)me.glide=false;sprites=[];parts=[];tasks=[];decoys=[];tickNo=0;time=0;acc=0;poseStart=0;
 if(staged()){duoStart();return}
 me=player(PAINTS[paintNo%4]);foes=[foe(0,5),foe(-2.6,4),foe(2.6,4.5)];
 cast(me,chara,slot);castFx(me,chara,slot);J.kick=slot===3?.18:.08;endAt=Math.max((MOVES[chara*4+slot][0]+4)/20,DURATION[chara*4+slot])+.8}
let last=null;
function frame(now){const dt=last===null?0:Math.min(.05,(now-last)/1000)*speed;last=now;time+=dt;acc+=dt;
 while(acc>=.05){acc-=.05;tick()}
 if(loop&&time>endAt){if(chara===0&&slot===0)paintNo++;start()}
 draw();requestAnimationFrame(frame)}
