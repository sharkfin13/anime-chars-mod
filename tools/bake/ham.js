// ───── ハム (力と闘気) ─────
const RC1=0xFF3010,RC2=0xFFB030;
const AURA=(c,t)=>{base(c,t,{skin:'#ff7050',shirt:'#ff2810',arm:'#ff2810',legs:'#c01808',shoe:'#801000'});face(c,t,'#ffe060')};
const flames=(p,n=6,h=2.4)=>{for(let i=0;i<n;i++){const g=i*2.4+D.t*.7;S('AURA',p.add(Math.cos(g)*.7,.2+((i*.37+D.t*.11)%1)*h,Math.sin(g)*.7),i%3?RC1:RC2,.9)}};
const cracks=(p,r)=>{for(let i=0;i<9;i++){const g=i*.698+.3;let a=p.add(0,.04,0);for(let k=1;k<=3;k++){const b=p.add(Math.cos(g+(k%2)*.25)*r*k/3,.04,Math.sin(g+(k%2)*.25)*r*k/3);lray(a,b,.2/k+.06,1,'#2a0c04','#ff5018');a=b}}};
function bigFist(p,s){dbox(p,14*s,13*s,12*s,'#ff3818');for(let i=0;i<4;i++)dbox(p.add((i-1.5)*.21*s,.16*s,.5*s),3*s,6*s,7*s,'#ff7040');dbox(p.add(-.52*s,-.2*s,.25*s),4*s,4*s,7*s,'#ff7040');dbox(p.add(0,0,-.55*s),10*s,10*s,6*s,'#c01808')}
function tornado(p,h,r,t){for(let k=0;k<6;k++){const y=k/6*h,rr=r*(.35+k*.13),g=t*.9+k;for(let i=0;i<7;i++){const a=g+i*.45,b=a+.45;lray(p.add(Math.cos(a)*rr,y,Math.sin(a)*rr),p.add(Math.cos(b)*rr,y+.08,Math.sin(b)*rr),.14,.75,'#ff3010','#ffe0a0')}}}

const HAM=[
{me:1,solo:true,name:'猛ダッシュタックル',len:4.4,zoom:1.6,cam:[0,2.2,4],foes:[[-.8,6],[.8,6.4],[0,7.4]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const R=rage;let fs=0,crack=0;
  D.props=()=>{if(crack>0)cracks(vec3(0,0,0),crack);if(fs>0)bigFist(me.pos.add(0,1.1,1.5),fs)};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);if(R&&t%2===0&&t<60)flames(me.pos,4);
   if(t===1)mePose(4);
   if(t<10){D.dark=Math.min(.35,t*.05);crack=Math.min(3,t*.4);flames(me.pos,3+t/2|0,1.6);shake=Math.max(shake,t*.06);if(t===6){hhit(me.pos.add(0,1,0),RC2,2);fs=.6}}
   if(t===10){D.flash=.6;shake=1.8;ringAt(me.pos,RC1,6);hdust(me.pos,26,1.2)}
   if(t>=10&&t<=16){D.lines=1;D.dark=0;fs=R?2.2:1.6;const prev=me.pos;me.pos=vec3(0,0,Math.min(R?5.4:8.6,(t-9)*1.4));hstreak(prev.add(0,1,0),me.pos.add(0,1,0),RC1,60);hstreak(prev.add(0,1.4,0),me.pos.add(0,1.4,0),RC2,18);S('AURA',prev.add(0,1,0),RC1,1.8);
     foes.forEach(f=>{if(f.pos.z<=me.pos.z+2&&f.fxAt!==-2){hhit(f.pos.add(0,1,-.4),RC2,4);boomAt(f.pos.add(0,1,0),2.6,RC1);f.fxAt=-1;hitFoe(f,me.pos,R?.1:1.3,R?1.5:.8);f.fxAt=-2;shake=2;D.flash=.5}})}
   if(t===17){fs=0;D.lines=0;crack=0}
   // 全開中: 追いかけて空中から叩き落とす
   if(R&&t>=18&&t<30){const k=(t-18)/11;me.pos=vec3(0,Math.sin(k*1.57)*5,5.4+k*1.4);flames(me.pos,6,1);hstreak(me.pos,me.pos.add(0,-1.6,-.4),RC1,30);foes.forEach((f,i)=>{f.vel=vec3(0,0,0);f.pos=lerpV(f.pos,vec3((i-1)*.6,4.4,8),.35)})}
   if(R&&t===26){mePose(24);D.dark=.4}
   if(R&&t>=30&&t<34){fs=2.4;foes.forEach((f,i)=>{f.vel=vec3(0,0,0);f.pos=vec3((i-1)*.7,Math.max(0,4.4-(t-29)*1.3),8)});me.pos=vec3(0,Math.max(0,5-(t-29)*1.3),7);D.lines=1}
   if(R&&t===34){fs=0;D.lines=0;D.dark=0;D.flash=1;shake=2.8;const c=vec3(0,0,8);boomAt(c.add(0,.6,0),9,RC1);hhit(c.add(0,.8,0),RC2,9);ringAt(c,RC1,12);ringAt(c,RC2,8);hdust(c,40,1.6);crack=4.5;foes.forEach(f=>{f.fxAt=-1;hitFoe(f,c,.8,1.2)});D.props=()=>{if(D.t<60)cracks(c,4.5)}}
   return t<(R?80:64)})}},
{me:1,solo:true,name:'ぶん投げ',len:5,zoom:1.7,cam:[0,2.4,4],foes:[[0,2.2],[-1,7],[1.2,8.4]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const R=rage,f=foes[0],end=R?44:34;let spin=0,fly=0,tor=0,ang=0;
  D.props=()=>{if(tor>0)tornado(vec3(0,0,0),3.6*tor,2.6*tor,D.t)};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);if(R&&t%2===0)flames(me.pos,5);
   if(t===1)mePose(R?25:5);
   if(t<8){f.vel=vec3(0,0,0);f.pos=lerpV(vec3(0,0,2.2),vec3(0,1.9,.6),t/7);if(t===2){hhit(f.pos.add(0,1,0),RC2,2.4);shake=.8}}
   if(t>=8&&t<end){spin+=.28+(t-8)*(R?.022:.02);ang=spin;D.dark=Math.min(.4,(t-8)*.025);tor=Math.min(R?1.5:1,(t-8)/14);me.yaw=ang*180/Math.PI;const prev=f.pos;f.vel=vec3(0,0,0);f.pos=vec3(-Math.sin(ang)*2.1,1.3+Math.sin(ang*.5)*.3,Math.cos(ang)*2.1);f.yaw+=40;
     hstreak(prev.add(0,.8,0),f.pos.add(0,.8,0),R?RC1:RC2,34);shake=Math.max(shake,(t-8)/(end-8)*(R?1.4:.9));D.lines=(t-8)/(end-8);if(t%5===0){ringAt(vec3(0,0,0),R?RC1:0xFFFFFF,3+(t-8)*.2);hdust(vec3(0,0,0),10,.8)}
     foes.slice(1).forEach(o=>{o.vel=vec3(0,0,0);o.pos=lerpV(o.pos,vec3((o.home.x)*.9,0,o.home.z),.2)})}
   if(t===end){me.yaw=0;tor=0;D.lines=0;D.dark=0;D.flash=.9;shake=2.4;mePose(R?26:5);ringAt(vec3(0,0,1),RC1,R?10:7);hdust(vec3(0,0,1),30,1.3);f.pos=vec3(0,1.6,1.6);fly=t}
   if(fly&&t>fly&&t<=fly+22){const k=t-fly,prev=f.pos;f.vel=vec3(0,0,0);f.pos=vec3(0,1.6+k*(R?.5:.28),1.6+k*k*(R?.16:.09)+k*.8);f.yaw+=50;hstreak(prev.add(0,1,0),f.pos.add(0,1,0),RC1,R?90:50);S('GLOW',f.pos.add(0,1,0),RC2,2);S('RING',f.pos.add(0,1,0),0xFFFFFF,1.4+k*.1);
     foes.slice(1).forEach(o=>{if(o.fxAt!==-2&&f.pos.z>o.pos.z-.5){hhit(o.pos.add(0,1,0),RC2,3.4);boomAt(o.pos.add(0,1,0),3,RC1);o.fxAt=-1;hitFoe(o,vec3(0,0,0),1,1);o.fxAt=-2;shake=1.8}})}
   if(fly&&t===fly+23){f.gone=true;const p=f.pos.add(0,1,0);S('SPARK',p,0xFFFFFF,R?7:4.5);S('SPARK',p,RC2,R?5:3,1);hhit(p,0xFFFFFF,R?9:4);D.flash=R?.8:.3;if(R){boomAt(p,10,RC1);shake=2.4}}
   return t<(R?90:80)})}},
{me:1,solo:true,name:'爆裂ジャンプ',len:4.4,zoom:2.0,cam:[0,2.6,5],foes:[[-1.6,8.6],[1.6,9],[0,11]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const R=rage,rocks=[];let crack=0,land=null;
  D.props=()=>{if(crack>0)cracks(vec3(0,0,0),crack);if(land)cracks(land,R?4.5:3);rocks.forEach(r=>dbox(r.p,r.s,r.s,r.s,r.s%2?'#6a5a4a':'#8a7a62'))};
  const dur=R?32:16,far=R?9.8:8.8;
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);for(const r of rocks){r.p=r.p.add(r.v.x,r.v.y,r.v.z);r.v=r.v.add(0,-.035,0)}for(let i=rocks.length-1;i>=0;i--)if(rocks[i].p.y<-.2)rocks.splice(i,1);
   if(t===1)mePose(6);
   if(t<9){flames(me.pos,3+t/2|0,1.4);crack=t*.25;shake=Math.max(shake,t*.07)}
   if(t===9){crack=3.4;D.flash=.55;shake=2.2;boomAt(vec3(0,.3,0),3.4,RC1);ringAt(vec3(0,0,0),RC2,7);hdust(vec3(0,0,0),30,1.4);for(let i=0;i<18;i++){const g=i*.35;rocks.push({p:vec3(Math.cos(g),.3,Math.sin(g)),v:vec3(Math.cos(g)*.12,.25+(i%4)*.09,Math.sin(g)*.12),s:4+i%4*2})}}
   if(t>=9&&t<9+dur){const k=(t-9)/dur,prev=me.pos;const y=R?(k<.3?Math.sin(k/.3*1.57)*5.5:k<.75?5.5-(k-.3)*1.5:4.8*(1-((k-.75)/.25)**2)):Math.sin(k*3.14159)*5;me.pos=vec3(0,Math.max(0,y),k*far);
     me.glide=R&&k>=.3&&k<.75;if(R&&t===9+Math.ceil(dur*.3))mePose(27);D.lines=R&&k>.3?.9:.5;hstreak(prev.add(0,.8,0),me.pos.add(0,.8,0),RC1,R?40:28);S('AURA',prev.add(0,.8,0),RC2,1.2);if(R)flames(me.pos,4,1)}
   if(t===9+dur){me.pos=vec3(0,0,far);me.glide=false;D.lines=0;D.flash=R?1:.6;shake=R?2.8:2;mePose('s_land');land=vec3(0,0,far);const c=land.add(0,.6,0);boomAt(c,R?9:5,RC1);hhit(c,RC2,R?9:5);ringAt(land,RC1,R?13:8);if(R){ringAt(land,RC2,9);ringAt(land,0xFFFFFF,5)}hdust(land,R?40:24,R?1.7:1.1);smashAll(c,R?1.4:.8,R?1.2:.8);for(let i=0;i<14;i++){const g=i*.45;rocks.push({p:land.add(Math.cos(g),.3,Math.sin(g)),v:vec3(Math.cos(g)*.16,.2+(i%3)*.1,Math.sin(g)*.16),s:5+i%3*2})}}
   if(t>9+dur+24){land=null;crack=0}
   return t<dur+60})}},
{me:1,solo:true,cutin:true,name:'赤オーラ全開',len:6,zoom:1.8,cam:[0,2.4,3],foes:[[-3,4],[3,4.4],[-1.8,6.4],[2,6.8]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let giant=0,crack=0,pill=0,rise=0;
  const R=Array.from({length:22},(_,i)=>({g:i*2.4,r:2+(i%5)*.8,s:4+(i%4)*2,h:.6+(i%6)*.5}));
  D.props=()=>{const t=D.t;if(crack>0)cracks(vec3(0,0,0),crack);if(rise>0)R.forEach((q,i)=>dbox(vec3(Math.cos(q.g)*q.r,q.h*rise+Math.sin(t*.2+i)*.1,Math.sin(q.g)*q.r),q.s,q.s,q.s,i%2?'#6a5a4a':'#8a7a62'));
   if(giant>0)humanoid(vec3(0,0,1.1),0,AURA,poseNow('gn_open',time-.6),.66*Math.min(1,giant),false,1+giant*2.2);
   if(pill>0){lray(vec3(0,0,0),vec3(0,12,0),2.2*pill,.5,'#ff2000','#ffb040');for(let i=0;i<6;i++){const g=i*1.047+t*.3;lray(vec3(Math.cos(g)*1.4,0,Math.sin(g)*1.4),vec3(Math.cos(g+1.5)*.4,9,Math.sin(g+1.5)*.4),.3*pill,.8,'#ff3010','#ffd060')}}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   {const e=k=>k*k*(3-2*k);D.yaw=t<20?2.6:t<34?2.6-2*e((t-20)/14):t<72?.6:t<90?.6+2*e((t-72)/18):2.6;D.pitch=t>=26&&t<72?.08:.2;D.zoom=t>=56&&t<90?2.8:1.7}
   if(t===20)mePose(7);
   if(t>=20&&t<56){D.dark=Math.min(.6,(t-19)*.05);crack=Math.min(5,(t-20)*.16);rise=Math.min(1.4,(t-20)*.05);flames(me.pos,4+(t-20)/4|0,2.6);shake=Math.max(shake,(t-20)*.035);D.lines=(t-20)/50;if(t%6===0){ringAt(vec3(0,0,0),RC1,3+(t-20)*.2);hstreak(vec3(Math.sin(t)*3,9,Math.cos(t)*3),vec3(0,1,0),RC2,26)}}
   if(t===56){D.dark=.2;D.flash=1;D.lines=0;shake=2.8;pill=1.4;giant=.1;mePose('gn_open');const c=vec3(0,1,0);boomAt(c,9,RC1);for(let i=0;i<3;i++)ringAt(vec3(0,0,0),i%2?RC2:RC1,7+i*4);hdust(vec3(0,0,0),44,1.8);smashAll(vec3(0,0,0),1.6,1.3);R.forEach(q=>q.r*=1.8)}
   if(t>56&&t<100){giant=Math.min(1,giant+.13);pill=Math.max(.35,pill-.05);flames(me.pos,7,3.4);rise=Math.max(.6,rise-.02);shake=Math.max(shake,.35)}
   if(t===72)D.dark=0;
   if(t>=100){giant=Math.max(0,giant-.08);pill=Math.max(0,pill-.04);rise=Math.max(0,rise-.08);crack=Math.max(0,crack-.4);flames(me.pos,3,2)}
   return t<120})}}];
