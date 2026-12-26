// ───── ヒレの新しい技 ─────
const HC=0xFFA030,HY=0xFFE060;
// 立体の歯車。u,v が歯車の面、spin で回る
function gear3d(c,r,spin,u,v,col,thick=.16,teeth=10,hole=true){const n=u.crossProduct(v).normalize().multiply(thick/2);
 const at=(a,q,s)=>c.add(u.x*Math.cos(a)*q+v.x*Math.sin(a)*q+n.x*s,u.y*Math.cos(a)*q+v.y*Math.sin(a)*q+n.y*s,u.z*Math.cos(a)*q+v.z*Math.sin(a)*q+n.z*s);
 const N=teeth*2,dark='#7a4a18',rim=col,mid='#8a8f9c';
 for(let i=0;i<N;i++){const a=spin+i/N*6.2832,b=spin+(i+1)/N*6.2832,R=i%2?r*.8:r,r0=r*.52;
  for(const s of[-1,1])quad([at(a,r0,s),at(a,R,s),at(b,R,s),at(b,r0,s)],s>0?rim:'#d08020');
  quad([at(a,R,-1),at(b,R,-1),at(b,R,1),at(a,R,1)],dark);
  if(i%2===0){quad([at(a,r*.8,-1),at(a,r,-1),at(a,r,1),at(a,r*.8,1)],dark);quad([at(b,r*.8,-1),at(b,r,-1),at(b,r,1),at(b,r*.8,1)],dark)}
  if(i%Math.round(N/5)===0)for(const s of[-1,1])quad([at(a-.09,r*.1,s),at(a-.07,r0,s),at(a+.07,r0,s),at(a+.09,r*.1,s)],mid)}
 if(hole)for(let i=0;i<8;i++){const a=spin+i/8*6.2832,b=spin+(i+1)/8*6.2832;for(const s of[-1.3,1.3])quad([c.add(n.x*s,n.y*s,n.z*s),at(a,r*.18,s),at(b,r*.18,s),c.add(n.x*s,n.y*s,n.z*s)],'#ffe060')}}
const X=vec3(1,0,0),Y=vec3(0,1,0),Z=vec3(0,0,1);
function hireStage(){D.streaks=[];D.hits=[];D.debris=[];D.lines=0;D.impact=0}
const hstreak=(a,b,col,w=14)=>D.streaks.push({a,b,col,w,age:0});
const hhit=(p,col,size)=>D.hits.push({p,col,size,age:0,seed:p.x*7+p.y*3+size});
const hdust=(at,n=20,pow=1)=>{for(let i=0;i<n;i++){const g=i*6.2832/n,v=(.12+(i%4)*.05)*pow;D.debris.push({p:at.add(Math.cos(g)*.5,.1,Math.sin(g)*.5),v:vec3(Math.cos(g)*v*2,(.18+(i%5)*.07)*pow,Math.sin(g)*v*2),age:0})}};
function hdecay(){D.streaks=D.streaks.filter(q=>++q.age<7);D.hits=D.hits.filter(q=>++q.age<7);for(const q of D.debris){q.age++;q.p=q.p.add(q.v);q.v=q.v.add(0,-.05,0)}D.debris=D.debris.filter(q=>q.age<18&&q.p.y>-.1)}
const sparks=(p,n,col)=>{for(let i=0;i<n;i++)S('SPARK',p.add(Math.sin(i*2.4+D.t)*.5,Math.cos(i*3.1+D.t)*.5,Math.sin(i*1.7)*.3),i%2?0xFFFFFF:col,.35)};
const ringAt=(p,col,size)=>S('RING',vec3(p.x,.12,p.z),col,size);

const SOLO=[
{me:2,solo:true,name:'ギアソー',len:3.8,zoom:1.25,cam:[0,1.4,3.6],foes:[[-1.6,6],[0,7.2],[1.6,6]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let saws=[];
  D.props=()=>saws.forEach(s=>{gear3d(s.p,s.r,s.spin,s.u,s.v,'#ffa030');});
  Tasks.run(a=>{const t=D.t=a+1;hdecay();
   if(t===1){mePose('v_throw')}
   if(t<=9){const k=Math.min(1,t/7);saws=[-1,1].map(d=>({d,p:vec3(d*1.5,1.3,.1),r:1.05*k,spin:t*t*.09*d,u:X,v:Y}));if(t%2)saws.forEach(s=>sparks(s.p,3,HC))}
   if(t===10){D.flash=.35;shake=.6}
   if(t>=10&&t<=40){const k=(t-10)/30;saws.forEach(s=>{const d=s.d,prev=s.p;
     s.p=vec3(d*(1.5+Math.sin(k*3.1416)*2.2)-d*Math.sin(k*3.1416)**3*3.4,1.2,.1+Math.sin(k*3.1416)*7.4);s.spin+=1.1*d;s.r=1.05+Math.sin(k*3.1416)*.25;
     const tilt=Math.sin(k*3.1416);s.u=X;s.v=vec3(0,1-tilt*.93,tilt).normalize();
     hstreak(prev,s.p,HC,20);ringAt(s.p,HC,1.2);
     foes.forEach(f=>{if(Math.hypot(f.pos.x-s.p.x,f.pos.z-s.p.z)<1.5){sparks(f.pos.add(0,1,0),6,HY);if(t%3===0){hhit(f.pos.add(0,1.1,-.3),HC,1.8);f.fxAt=-1;hitFoe(f,vec3(f.pos.x,0,f.pos.z-1),.04,.18);shake=Math.max(shake,.35)}}})})}
   if(t===37)mePose('v_catch');
   if(t===41){saws.forEach(s=>{sparks(s.p,14,HY);hhit(s.p,HY,2)});D.flash=.4;shake=1}
   if(t>=41&&t<50)saws.forEach(s=>{s.r*=.72;s.spin+=.5*s.d;s.p=lerpV(s.p,vec3(s.d*.4,1.2,.4),.4)});
   if(t===50)saws=[];
   return t<76})}},
{me:2,solo:true,name:'ジェットブースター',len:3.6,zoom:1.8,cam:[0,3.6,3.6],foes:[[-1.4,7],[0,6],[1.4,7.2],[.2,8.2]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let pack=0,fire=0;
  D.props=()=>{if(!pack)return;const p=me.pos;for(const x of[-.34,.34]){dbox(p.add(x,1.05,-.34),6*pack,12*pack,6*pack,'#8a8f9c');dbox(p.add(x,1.45,-.34),7*pack,3*pack,7*pack,'#ffa030');dbox(p.add(x,.62,-.34),4*pack,3*pack,4*pack,'#3a3a46')}
   gear3d(p.add(0,1.15,-.52),.42*pack,D.t*.5,X,Y,'#ffa030',.08,8)};
  const jet=()=>{for(const x of[-.34,.34]){const n=me.pos.add(x,.45,-.4);S('GLOW',n,0xFF7010,.9);S('GLOW',n.add(0,-.35,-.1),HY,.55);spawn(0,'FLAME',n,6,.1,.06);spawn(0,'LARGE_SMOKE',n.add(0,-.5,-.3),2,.15,.02)}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose('v_jet');
   if(t<=8){pack=Math.min(1,t/6);if(t===6){hhit(me.pos.add(0,1.1,-.5),HC,2);shake=.4}}
   if(t>=6&&t<11){jet();D.lines=.3}
   if(t===11){D.flash=.45;shake=1.3;ringAt(me.pos,HC,5);ringAt(me.pos,0xFFFFFF,3);hdust(me.pos,24)}
   if(t>=11&&t<=26){const k=(t-11)/15,e=1-(1-k)**3,prev=me.pos;me.pos=vec3(0,e*5.6,e*2.2);jet();hstreak(prev.add(0,.5,-.3),me.pos.add(0,.5,-.3),HC,26);D.lines=.6*(1-k)}
   if(t>26&&t<34){me.pos=vec3(0,5.6+Math.sin(t)*.08,2.2);jet();D.lines=0}
   if(t===32){mePose('v_dive');S('SPARK',me.pos.add(.4,2,.4),0xFFFFFF,2.4)}
   if(t>=34&&t<=39){const k=(t-33)/6,prev=me.pos;me.pos=vec3(0,5.6*(1-k*k),2.2+k*4.6);jet();D.lines=1;hstreak(prev.add(0,1,0),me.pos.add(0,1,0),HC,44);S('GLOW',me.pos.add(0,.9,.5),0xFF5010,2.6)}
   if(t===40){D.lines=0;D.flash=.8;shake=2.4;me.pos=vec3(0,0,6.6);mePose('s_land');const c=vec3(0,.8,6.8);boomAt(c,6,0xFF7010);hhit(c,HC,7);ringAt(c,HC,9);ringAt(c,0xFFFFFF,5);hdust(vec3(0,0,6.8),34,1.3);smashAll(c,1.1,1.1);
     for(let i=0;i<10;i++){const g=i*.628;S('GEAR',c.add(Math.cos(g)*2.2,.3+(i%3)*.5,Math.sin(g)*2.2),HC,.7,i%2?1:-1)}}
   if(t===46)pack=0;
   return t<72})}},
{me:2,solo:true,name:'ドローン部隊',len:4.6,zoom:1.5,cam:[0,2.2,4],foes:[[-2.4,6.4],[0,7.6],[2.4,6.2]],
 run(){poseStart=-999;hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const drones=[];let beams=[],shots=[];
  const drone=(p,i)=>{const bob=Math.sin(D.t*.35+i*2)*.08,c=p.add(0,bob,0);dbox(c,9,5,9,'#8a8f9c');dbox(c.add(0,.2,0),5,2,5,'#ffa030');dbox(c.add(0,-.02,.3),3,3,1,D.t%6<3?'#ff3020':'#ffe060');
   for(const x of[-.55,.55]){dbox(c.add(x*.62,0,0),6,1,1,'#3a3a46');gear3d(c.add(x,.08,0),.3,D.t*1.6*(x>0?1:-1),X,Z,'#ffa030',.04,6,false)}};
  D.props=()=>{drones.forEach((d,i)=>drone(d.p,i));
   // 細かい弾: 玉と、後ろに小さくなる尾
   for(const s of shots){const k=s.age/5;dbox(lerpV(s.a,s.b,k),3.2,3.2,3.2,'#fff4b0');dbox(lerpV(s.a,s.b,Math.max(0,k-.08)),2.4,2.4,2.4,'#ffb030');dbox(lerpV(s.a,s.b,Math.max(0,k-.15)),1.6,1.6,1.6,'#ff7010')}for(const b of beams){for(let k=0;k<=14;k++){const q=lerpV(b.a,b.b,k/14);S('GLOW',q,k%2?0xFFFFFF:HC,b.w*.5)}}};
  const home=[vec3(-1.7,2.5,1),vec3(0,3.2,1.2),vec3(1.7,2.5,1)];
  Tasks.run(a=>{const t=D.t=a+1;hdecay();beams=[];
   if(t===1)mePose('h_make');
   if(t<12&&t%3===0)sparks(vec3(0,.8,.6),6,HC);
   if(t===13){D.flash=.3;for(let i=0;i<3;i++)drones.push({p:vec3(0,1,.5),i})}
   drones.forEach((d,i)=>{if(t>=13&&t<=24){const k=(t-12)/12,p=lerpV(vec3(0,1,.5),home[i],1-(1-k)**3);hstreak(d.p,p,HC,12);d.p=p}
     else if(t>24&&t<66){const f=foes[(i+Math.floor((t-25)/14))%3],want=vec3(f.pos.x+(i-1)*.6,2.6+(i===1?.6:0),f.pos.z-2.6);d.p=lerpV(d.p,want,.16)}
     else if(t>=66&&t<80){d.p=lerpV(d.p,vec3((i-1)*1.1,3.1+(i===1?.8:0),3.6),.3)}
     else if(t>=92){const p=lerpV(d.p,me.pos.add(0,1.2,0),.2);hstreak(d.p,p,HC,8);d.p=p}});
   for(const s of shots){if(++s.age===5){S('SPARK',s.b,HY,.45);S('GLOW',s.b,HC,.35);
     if(s.n%4===0){const f=s.f;hhit(s.b,HC,.9);f.fxAt=-1;hitFoe(f,s.a,.05,.08);shake=Math.max(shake,.25)}}}
   shots=shots.filter(s=>s.age<5);
   // 3機がずらしながら撃ち続ける
   if(t>=27&&t<64)drones.forEach((d,i)=>{const f=foes[(i+Math.floor((t-25)/14))%3],m=d.p.add(0,-.1,.35),
     to=f.pos.add(Math.sin(t*2.1+i*3)*.35,1+Math.sin(t*1.3+i)*.45,0);shots.push({a:m,b:to,f,age:0,n:(t===28||i===0)?t:1});S('GLOW',m,HY,.4)});
   const core=vec3(0,2.4,5),mark=vec3(0,.6,6.8);
   if(t>=68&&t<80){D.dark=Math.min(.45,(t-67)*.06);drones.forEach(d=>beams.push({a:d.p,b:core,w:.5}));S('GLOW',core,0xFF7010,.4+(t-68)*.2);sparks(core,5,HY)}
   if(t>=80&&t<=86){D.dark=0;if(t===80){D.flash=.8;}beams.push({a:core,b:mark,w:2.6+Math.sin(t*3)});hstreak(core,mark,HC,60);shake=1.6;if(t%2===0){boomAt(mark.add((t%5)-2,0,0),3,0xFF7010);hdust(vec3(0,0,6.8),14)}}
   if(t===86){smashAll(mark,1.2,1.1);hhit(mark.add(0,.6,0),HC,7);ringAt(mark,HC,9)}
   if(t===104)drones.length=0;
   return t<92+20})}},
{me:2,solo:true,cutin:true,name:'機神ギアタイタン',len:7.4,zoom:1.7,cam:[0,2.5,2.4],foes:[[-3,8],[-1.4,9.6],[0,8.4],[1.6,9.8],[3.2,8.2]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let parts=[],punch=0,charge=0,beam=false,gone=false,crouch=0;const missiles=[];
  // [x,y,z, 幅,高さ,奥行き(16分の1), 色, 合体する時刻]
  const M=[[-.75,.2,.1,13,6,19,'#3a3a46',26],[.75,.2,.1,13,6,19,'#3a3a46',26],[-.72,.95,0,10,19,10,'#8a8f9c',29],[.72,.95,0,10,19,10,'#8a8f9c',29],
   [-.72,1.0,.34,11,9,2,'#ffa030',31],[.72,1.0,.34,11,9,2,'#ffa030',31],[0,1.75,0,30,9,15,'#3a3a46',33],[0,2.45,-.1,36,15,18,'#c87820',36],[-.55,2.5,.5,11,10,3,'#ffa030',38],[.55,2.5,.5,11,10,3,'#ffa030',38],
   [0,3.15,-.35,26,7,10,'#8a8f9c',40],[-1.55,2.85,0,15,13,17,'#ffa030',43],[1.55,2.85,0,15,13,17,'#ffa030',43],[-1.7,2.05,0,9,17,9,'#8a8f9c',46],[1.7,2.05,0,9,17,9,'#8a8f9c',46],
   [-1.75,1.3,.1,15,13,16,'#c87820',48],[1.75,1.3,.1,15,13,16,'#c87820',48],[-.34,4.1,-.3,3,9,3,'#ffe060',52],[.34,4.1,-.3,3,9,3,'#ffe060',52]];
  D.props=()=>{if(gone)return;const t=D.t,bob=t>56?Math.sin(t*.25)*.03:0;
   M.forEach((q,i)=>{const [x,y,z,w,h,d,col,at]=q;if(t<at-9)return;let k=Math.min(1,(t-(at-9))/9);k=k*k*k;const g=i*2.4,from=vec3(x+Math.cos(g)*6,y+3+(i%4),z+Math.sin(g)*5);
    let p=lerpV(from,vec3(x,y+bob-(y>1.5?crouch:0),z),k);if((i===14||i===16)&&punch)p=p.add(0,.5*punch,1.6*punch);
    if(t>=124){const e=(t-124)/10;p=p.add(Math.cos(g)*e*e*5,e*3-e*e*(2+i%3),Math.sin(g)*e*e*5)}
    dbox(p,w,h,d,col);if(k<1&&t%2)S('SPARK',p,HY,.4)});
   if(t>=38&&t<124){const c=vec3(0,2.45-crouch+bob,.68);gear3d(c,.62+charge*.2,t*(.12+charge*.9),X,Y,charge>.5?'#ffe060':'#ffa030',.14,12);S('GLOW',c.add(0,0,.15),charge?0xFFF0A0:0xFF8020,.5+charge*1.4)}
   if(t>=43&&t<124)for(const x of[-2.1,2.1])gear3d(vec3(x,2.85-crouch+bob,0),.55,t*.3*Math.sign(x),Z,Y,'#8a8f9c',.1,9);
   if(t>=55&&t<124)for(const x of[-.22,.22]){dbox(vec3(x,3.2-crouch+bob,-.02),3,2,1,'#60ffff')}
   for(const m of missiles)if(!m.done){dbox(m.p,3,3,6,'#e8e8f0');dbox(m.p.add(0,0,-.22),4,4,2,'#ff4030')}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   // 合体は正面から見せて、攻撃で背中側に回る
   {const e=k=>k*k*(3-2*k),a0=2.6,a1=.55;D.yaw=t<20?a0:t<32?a0+(a1-a0)*e((t-20)/12):t<64?a1+(t-32)*.006:t<84?a1+.19+(a0-.2-a1-.19)*e((t-64)/20):a0-.2;D.pitch=t>=26&&t<64?.08:.2;D.zoom=t>=28&&t<64?1.25:1.8}
   // ヒレは胸の上の操縦席に乗りこむ
   if(t===20){mePose('h_switch')}
   if(t>=26&&t<52){D.dark=.25;if(t%3===0){shake=Math.max(shake,.45);ringAt(vec3(0,0,0),HC,3+(t%9)*.5)}}
   if(t===34){mePose('v_jet')}
   if(t>=38&&t<=46){const k=(t-38)/8;me.pos=vec3(0,lerpV(vec3(0,0,0),vec3(0,2.75,0),k).y+Math.sin(k*3.14)*1.6,-.1);hstreak(me.pos,me.pos.add(0,-.8,0),HC,14)}
   if(t>46&&t<124)me.pos=vec3(0,2.75-crouch,-.12);
   if(t===47)mePose('v_sit');
   if(t===55){D.dark=0;D.flash=.7;shake=1.8;ringAt(vec3(0,0,0),HC,11);ringAt(vec3(0,0,0),0xFFFFFF,7);hhit(vec3(0,3.2,.6),HY,5);hdust(vec3(0,0,0),30)}
   // ミサイル一斉発射
   if(t===62)mePose('v_push');
   if(t>=62&&t<76&&t%2===0){const i=(t-62)/2,x=i%2?1.55:-1.55;missiles.push({p:vec3(x,3.4,.2),from:vec3(x,3.4,.2),f:foes[i%5],at:t,done:false});S('GLOW',vec3(x,3.5,.3),HY,1.2);shake=Math.max(shake,.4)}
   for(const m of missiles){if(m.done)continue;const k=(t-m.at)/12,to=m.f.pos.add(0,.8,0),prev=m.p;m.p=lerpV(m.from,to,k*k).add(0,Math.sin(Math.min(1,k)*3.14)*3,0);S('SPARK',prev,HC,.5);spawn(0,'LARGE_SMOKE',prev,1,.05,.01);hstreak(prev,m.p,HC,7);
     if(k>=1){m.done=true;boomAt(to,3,0xFF7010);hhit(to,HC,3);m.f.fxAt=-1;hitFoe(m.f,to.add(0,0,-1),.12,.3);shake=1.2}}
   // 腕を構えて胸の大砲をためる
   if(t>=88&&t<104){charge=(t-88)/15;punch=Math.min(1,(t-88)/8);crouch=Math.min(.35,(t-88)*.04);D.dark=Math.min(.55,(t-87)*.05);D.lines=charge;
     const c=vec3(0,2.45-crouch,.9);for(let i=0;i<5;i++){const g=i*1.256+t*.5,r=3*(1-((t*.13+i*.2)%1));S('SPARK',c.add(Math.cos(g)*r,Math.sin(g)*r,r*.3),i%2?HY:HC,.6)}shake=Math.max(shake,charge*.7)}
   if(t===104){D.dark=0;D.lines=0;D.flash=1;beam=true;mePose('v_push')}
   if(t>=104&&t<120){const sweep=Math.sin((t-104)/16*6.2832)*3.4,c=vec3(0,2.45-crouch,.9),end=vec3(sweep,.6,10);
     for(let k=0;k<=22;k++){const q=lerpV(c,end,k/22);S('GLOW',q,k%2?0xFFFFFF:0xFFB030,1.2+k*.11);if(k%4===t%4)S('RING',q,HC,.9+k*.08)}
     hstreak(c,end,HC,90);hstreak(c,end,0xFFFFFF,40);shake=1.8;if(t%2===0){boomAt(end,3.4,0xFF7010);hdust(vec3(end.x,0,end.z),10);foes.forEach(f=>{if(Math.abs(f.pos.x-sweep)<1.8){f.fxAt=-1;hitFoe(f,c,.5,.5)}})}}
   if(t===120){beam=false;charge=0;const c=vec3(0,1,9);D.flash=1;shake=2.6;boomAt(c,11,0xFF7010);boomAt(c.add(-3,.5,0),6);boomAt(c.add(3,1,0),6);ringAt(c,HC,13);hhit(c.add(0,1,0),HY,10);smashAll(c,1.5,1.3)}
   if(t>=120){punch=Math.max(0,punch-.12);crouch=Math.max(0,crouch-.04)}
   // 分解して着地
   if(t===124){D.flash=.4;shake=1;mePose('v_jet');for(let i=0;i<12;i++){const g=i*.524;S('GEAR',vec3(Math.cos(g)*1.6,1.6+(i%3)*.7,Math.sin(g)),HC,.8,i%2?1:-1)}}
   if(t>=124&&t<=132){const k=(t-124)/8;me.pos=vec3(0,2.75*(1-k*k),0)}
   if(t===133){gone=true;me.pos=vec3(0,0,0);ringAt(vec3(0,0,0),HC,4)}
   return t<150})}}];
