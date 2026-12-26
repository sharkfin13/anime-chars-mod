var duo=false,D=null;
const yawTo=(a,b)=>Math.atan2(-(b.x-a.x),b.z-a.z)*180/Math.PI;
const S=(type,at,color,size,turn=0)=>sprite(null,type,at,color,size,turn);
const lerpV=(a,b,k,lift=0)=>a.add((b.x-a.x)*k,(b.y-a.y)*k+Math.sin(k*Math.PI)*lift,(b.z-a.z)*k);
const clamp01=k=>Math.max(0,Math.min(1,k));
const trailLine=(a,b,c,n=18)=>{for(let k=0;k<=n;k++){const p=lerpV(a,b,k/n).add(0,1,0);S(k%3?'SPARK':'GLOW',p,k%2?0xFFFFFF:c,k%3?.45:.8)}};
const actor=(who,x,z,pose)=>{const A={who,pos:vec3(x,0,z),yaw:0,pose,at:0,alpha:1};A.set=p=>{A.pose=p;A.at=time};D.actors.push(A);return A};
const afterimg=A=>D.ghosts.push({who:A.who,pos:A.pos,yaw:A.yaw,pose:A.pose,at:A.at,age:0});
const boomAt=(at,size,col=0xFF7010)=>{S('IMPACT',at,0xFFFFFF,size*.6);S('IMPACT',at,col,size,.4);S('GLOW',at,0xFFB030,size*.9);S('RING',at.add(0,-.9,0),0xFFC040,size*1.3);
 spawn(0,'EXPLOSION_EMITTER',at,1,0,0);spawn(0,'FLAME',at,30,.5,.22);spawn(0,'LARGE_SMOKE',at,14,.6,.08)};
const smashAll=(c,p=1.2,u=1)=>foes.forEach(f=>{if(!f.gone){f.fxAt=-1;hitFoe(f,c,p,u)}});
function dbox(p,w,h,d,col){cube(v=>p.add(v.x/16,v.y/16,v.z/16),-w/2,-h/2,-d/2,w,h,d,col)}
function duoOverlay(){}
function punch(){}
// 最後の決めポーズは入れない
const KIME=['gn_sheath','gn_snap','s_cool'];
const mePose=p=>{if(KIME.includes(p)&&D.t>5)p='stand';poseId=p;poseStart=time};
