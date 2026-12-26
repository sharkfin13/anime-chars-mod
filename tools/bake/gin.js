// ───── ギンの新しい技 ─────
const GC=0x60D8FF,GW=0xE8FBFF;
const LIGHT=(c,t)=>{base(c,t,{skin:'#c8f4ff',shirt:'#60d8ff',legs:'#3aa8e0',shoe:'#2a80c0'});face(c,t,'#ffffff');hair(c,t,'#e8fbff')};
const after=(pos,yaw,pose,k,alpha,look=LIGHT)=>humanoid(pos,yaw,look,poseNow(pose,time-k/20),alpha,false);
// 光の線 (十字に2枚の板を重ねて、外側は水色・芯は白)
function lray(a,b,w,alpha=1,col='#60d8ff',core='#ffffff'){const d=b.subtract(a).normalize(),u=Math.abs(d.y)>.95?vec3(1,0,0):d.crossProduct(vec3(0,1,0)).normalize(),v=d.crossProduct(u).normalize(),m=a.add((b.x-a.x)/2,(b.y-a.y)/2,(b.z-a.z)/2);
 for(const[n,k,c,al]of[[u,1,col,.55],[v,1,col,.55],[u,.34,core,.95],[v,.34,core,.95]]){const s=w*k/2;quad([a,m.add(n.x*s,n.y*s,n.z*s),b,m.add(-n.x*s,-n.y*s,-n.z*s)],c,al*alpha)}}
// 本体は消えるので、構えは薄い残像で見せる
const shade_=(a=.4)=>{after(me.pos,me.yaw,poseId,(time-poseStart)*20,a);after(me.pos.add(.22,0,-.12),me.yaw,poseId,Math.max(0,(time-poseStart)*20-2),a*.45)};
const shards=(p,n,pow=1)=>{for(let i=0;i<n;i++){const g=i*2.4,h=Math.cos(i*1.7);S('SPARK',p.add(Math.cos(g)*pow*(.3+(i%4)*.3),h*pow,Math.sin(g)*pow*(.3+(i%3)*.3)),i%2?GW:GC,.45)}};

const GIN=[
{me:3,solo:true,name:'残光一閃',len:3.4,zoom:1.65,cam:[0,1.6,4.4],foes:[[-2,4.6],[1.6,5.8],[-1.2,7.4],[1.8,8.6]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const marks=[],lines=[];let burst=-1;
  D.props=()=>{if(D.t>=28&&D.t<48)shade_(.45);marks.forEach(m=>{if(m.a>0)after(m.pos,m.yaw,'gn_dash',8,m.a)});lines.forEach(l=>{const age=D.t-l.at;lray(l.a,l.b,burst>0?Math.max(0,1.3-(D.t-burst)*.11):Math.max(.22,1.7-age*.22))})};
  // ジグザグに9回、2コマごとに次の場所へ
  const path=[[-3.6,3.6],[3.4,5],[-3.2,6.2],[3.6,7.6],[-3.4,8.8],[2.8,3.8],[-1,10],[3,9.6],[0,11.2]].map(([x,z])=>vec3(x,0,z));
  const hop=(t,i)=>{const from=me.pos,to=path[i];me.yaw=yawTo(from,to);
    for(let k=0;k<4;k++)marks.push({pos:lerpV(from,to,k/4),yaw:me.yaw,a:.25+k*.18});
    me.pos=to;lines.push({a:from.add(0,1.1,0),b:to.add(0,1.1,0),at:t});hstreak(from.add(0,.6,0),to.add(0,.6,0),GC,30);hstreak(from.add(0,1.6,0),to.add(0,1.6,0),GW,10);
    shards(from.add(0,1,0),6);hdust(from,8,.8);ringAt(from,GC,1.6);shake=Math.max(shake,1);D.flash=Math.max(D.flash,.18);
    foes.forEach(f=>{const A=from,d=to.subtract(from),k=Math.max(0,Math.min(1,((f.pos.x-A.x)*d.x+(f.pos.z-A.z)*d.z)/(d.x*d.x+d.z*d.z)));if(Math.hypot(f.pos.x-A.x-d.x*k,f.pos.z-A.z-d.z*k)<1.3){f.hurt=8;sparks(f.pos.add(0,1,0),5,GC);f.yaw+=50}})};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);for(const m of marks)m.a-=.035;
   // 低く構えて一瞬ためる
   if(t===1)mePose('gn_dash');
   if(t===3){me.alpha=0;shards(vec3(0,1,0),14)}
   if(t===52){me.alpha=1;shards(me.pos.add(0,1,0),12);ringAt(me.pos,GC,2)}
   if(t<10){D.dark=t*.04;for(let i=0;i<3;i++){const g=i*2.1+t,r=2.6*(1-t/10);S('SPARK',vec3(Math.cos(g)*r,.8+Math.sin(g)*r*.4,.3),GC,.6)}shake=Math.max(shake,t*.04)}
   if(t===9){S('SPARK',vec3(0,1.6,0),GW,3);D.flash=.3}
   if(t>=10&&t<28){D.dark=.3;D.lines=1;if(t%2===0)hop(t,(t-10)/2)}
   if(t===28){D.lines=0;me.yaw=180;mePose('gn_sheath');hdust(me.pos,20,1.1)}
   if(t===37)mePose('gn_snap');
   if(t===41){burst=t;D.dark=0;D.flash=.9;shake=2.5;foes.forEach(f=>{const p=f.pos.add(0,1,0);lines.push({a:p.add(-1.9,-1.1,0),b:p.add(1.9,1.4,0),at:t},{a:p.add(1.8,-1,0),b:p.add(-1.8,1.3,0),at:t});hhit(p,GC,3.6);shards(p,16,1.4)});smashAll(vec3(0,0,6.5),1,1);marks.forEach((m,i)=>{if(i%3===0)shards(m.pos.add(0,1,0),6)});marks.length=0}
   if(t===54)lines.length=0;
   return t<66})}},
{me:3,solo:true,name:'鏡像の舞',len:4.4,zoom:1.6,cam:[0,2.6,4],foes:[[-1,6.4],[1,6.4],[0,7.6]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const mid=vec3(0,0,6.8),C=[];let ang=0;
  D.props=()=>C.forEach(c=>{if(c.a<=0)return;const look=LIGHT;c.trail.forEach((q,k)=>{if(k%2===0)humanoid(q.pos,q.yaw,LIGHT,q.pose,c.a*(.12+k*.06),false)});humanoid(c.pos,c.yaw,look,poseNow(c.pose,c.at),c.a*.9,false);
     for(let k=1;k<c.trail.length;k++)lray(c.trail[k-1].pos.add(0,1,0),c.trail[k].pos.add(0,1,0),.05+k*.05,c.a*.8)});
  const set=(c,p)=>{c.pose=p;c.at=time};
  // 分身を1体、敵の向こう側まで斬り抜けさせる
  const slashThrough=(c,t)=>{c.go={from:c.pos,to:vec3(mid.x*2-c.pos.x,0,mid.z*2-c.pos.z),at:t};c.yaw=yawTo(c.go.from,c.go.to);set(c,'gn_dash')};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose('gn_snap');
   if(t===3){me.alpha=0;shards(vec3(0,1,0),14)}
   if(t===80){me.alpha=1;shards(me.pos.add(0,1,0),12);ringAt(me.pos,GC,2)}
   if(t===7){D.flash=.45;shake=.8;for(let i=0;i<6;i++){C.push({i,pos:me.pos,yaw:0,pose:'gn_dash',at:time,a:1,trail:[],go:null,off:i*1.047});shards(me.pos.add(0,1,0),5)}}
   // 高速で敵のまわりを走る。だんだん速くなる
   if(t>=7&&t<62){ang+=.14+Math.min(.2,(t-7)*.005);C.forEach(c=>{const prev=c.pos;c.trail.push({pos:c.pos,yaw:c.yaw,pose:poseNow(c.pose,c.at)});if(c.trail.length>7)c.trail.shift();
       const g=c.off+ang*(c.i%2?1:-1),r=c.i%2?3.3:2.5,y=Math.max(0,Math.sin(t*.35+c.i*1.7))*(c.i%3===0?1.8:.5),orbit=mid.add(Math.cos(g)*r,y,Math.sin(g)*r);
       if(c.go){const k=(t-c.go.at)/4;c.pos=lerpV(c.go.from,c.go.to,Math.min(1,k),.6);if(k===.5){const p=mid.add(0,1.1,0),d=c.go.to.subtract(c.go.from).normalize();D.streaks.push({a:p.add(-d.x*2.4,c.i%3*.5-.5,-d.z*2.4),b:p.add(d.x*2.4,.5-c.i%3*.5,d.z*2.4),col:GC,w:30,age:0});hhit(p,GC,2.4);shards(p,8);shake=Math.max(shake,.8);foes.forEach(f=>{f.fxAt=-1;hitFoe(f,mid,.01,.06)})}if(k>=1)c.go=null}
       else{c.pos=lerpV(c.pos,orbit,Math.min(1,(t-6)/6));c.yaw=yawTo(prev,c.pos)}
       if(!c.go&&t%8===c.i)set(c,['gn_dash','s_spin','gn_dash','s_kick','gn_dash','s_swipe'][(c.i+(t>>3))%6])})
     foes.forEach((f,k)=>{f.yaw=yawTo(f.pos,C[(Math.floor(t/4)+k*2)%6].pos)})}
   const every=t<38?5:3;if(t>=18&&t<56&&t%every===0){const c=C[(t/every*5|0)%6];if(!c.go)slashThrough(c,t)}
   D.lines=t>=34&&t<62?.5:0;
   // ギン本人も回りこんで跳ぶ
   if(t>=30&&t<=34){const prev=me.pos;me.pos=lerpV(me.pos,vec3(-4,0,6),.55);me.yaw=yawTo(prev,me.pos);if(t===30)mePose('gn_dash');hstreak(prev.add(0,1,0),me.pos.add(0,1,0),GC,30)}
   if(t>=44&&t<=48){const prev=me.pos;me.pos=lerpV(me.pos,vec3(4,0,7.4),.55);me.yaw=yawTo(prev,me.pos);if(t===44)mePose('s_swipe');hstreak(prev.add(0,1,0),me.pos.add(0,1,0),GC,30)}
   // 全員で跳び上がって、一斉に斬り下ろす
   if(t>=62&&t<72){const k=(t-62)/10;C.forEach(c=>{const g=c.off+ang,prev=c.pos;c.go=null;c.trail.push({pos:c.pos,yaw:c.yaw,pose:poseNow(c.pose,c.at)});if(c.trail.length>7)c.trail.shift();
       c.pos=k<.6?mid.add(Math.cos(g)*3,Math.sin(k/.6*1.571)*4.2,Math.sin(g)*3):lerpV(c.pos,mid.add(Math.cos(g)*.5,0,Math.sin(g)*.5),.6);c.yaw=yawTo(c.pos,mid);if(t===62)set(c,'gn_open');if(t===68)set(c,'gn_dash');if(k>=.6)hstreak(prev.add(0,1,0),c.pos.add(0,1,0),GC,30)});
     const prev=me.pos;me.pos=k<.6?vec3(0,Math.sin(k/.6*1.571)*5,4):lerpV(me.pos,vec3(0,0,5.4),.6);me.yaw=0;if(t===62)mePose('gn_open');if(t===68){mePose('gn_dash');hstreak(prev.add(0,1,0),vec3(0,1,6),GC,44)}}
   if(t===72){D.lines=0;D.flash=.95;shake=2.5;me.pos=vec3(0,0,5.4);const p=mid.add(0,1,0);for(let i=0;i<8;i++){const g=i*.393;D.streaks.push({a:p.add(-Math.cos(g)*4.4,-Math.sin(g)*2.6,0),b:p.add(Math.cos(g)*4.4,Math.sin(g)*2.6,0),col:GC,w:26,age:0})}hhit(p,GC,6.5);ringAt(mid,GC,9);ringAt(mid,GW,6);shards(p,40,2.4);hdust(mid,30,1.3);smashAll(mid,1.1,1.2);mePose('gn_sheath')}
   if(t>=73)C.forEach(c=>{c.a-=.14;c.trail.shift();if(c.a>0&&t%2===0)shards(c.pos.add(0,1,0),3)});
   return t<90})}},
{me:3,solo:true,name:'光牢',len:4.6,zoom:1.7,cam:[0,2.4,4],foes:[[-1,6.6],[1,6.4],[.1,7.8]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const mid=vec3(0,0,7);let n=0,R=2.8,spin=0,lift=0,gone=false;const born=[];
  const post=i=>mid.add(Math.cos(i*.785+spin)*R,0,Math.sin(i*.785+spin)*R);
  D.props=()=>{if(D.t>=3&&D.t<64)shade_(.38);if(gone)return;for(let i=0;i<n;i++){const k=Math.min(1,(D.t-born[i])/4),p=post(i),q=post((i+1)%8);lray(p.add(0,9*(1-k),0),p.add(0,4.2+9*(1-k),0),.55);
     if(k>=1&&i+1<n)for(const y of[.15,2.1,4])lray(p.add(0,y,0),q.add(0,y,0),.22,.9);else if(k>=1&&n===8)for(const y of[.15,2.1,4])lray(p.add(0,y,0),q.add(0,y,0),.22,.9)}
    if(n===8)for(let i=0;i<8;i++)lray(post(i).add(0,4.2,0),mid.add(0,5.6,0),.18,.8)};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose('gn_cast');
   if(t===3){me.alpha=0;shards(vec3(0,1,0),14)}
   if(t===76){me.alpha=1;shards(me.pos.add(0,1,0),12);ringAt(me.pos,GC,2)}
   if(t>=8&&t<=22&&t%2===0&&n<8){born[n]=t;const p=post(n);n++;hhit(p.add(0,.2,0),GC,2);ringAt(p,GC,1.8);hdust(p,6,.6);shake=.45}
   if(t>=8&&t<70)D.dark=Math.min(.35,(t-7)*.05);
   if(t===26){D.flash=.45;ringAt(mid,GW,7);mePose('gn_open')}
   if(t>=28&&t<56){spin+=.015+(t-28)*.002;lift=Math.min(1.5,(t-28)*.09);foes.forEach((f,i)=>{f.vel=vec3(0,0,0);f.pos=vec3(f.pos.x,lift+Math.sin(t*.3+i)*.12,f.pos.z);f.yaw+=6;if(t%4===i){hhit(f.pos.add(0,1,0),GC,1.2)}});if(t%2===0)S('SPARK',mid.add(Math.cos(t)*R*.8,(t%8)*.5,Math.sin(t)*R*.8),GW,.5)}
   if(t===50)mePose('gn_snap');
   if(t>=56&&t<64){R=Math.max(.15,R*.66);spin+=.25;shake=Math.max(shake,1);foes.forEach(f=>{f.vel=vec3(0,0,0);f.pos=lerpV(f.pos,mid.add(0,1.5,0),.3)})}
   if(t===64){gone=true;D.dark=0;D.flash=1;shake=2.4;const c=mid.add(0,2,0);hhit(c,GW,9);ringAt(mid,GC,11);ringAt(mid,GW,7);shards(c,60,3.2);for(let i=0;i<10;i++){const g=i*.628;D.streaks.push({a:c,b:c.add(Math.cos(g)*5,Math.sin(g)*3.5,Math.sin(g*2)),col:GC,w:26,age:0})}smashAll(mid,1.4,1.2)}
   return t<88})}},
{me:3,solo:true,cutin:true,name:'白夜・千の残像',len:7.4,zoom:1.8,cam:[0,2.4,3.6],foes:[[-1.6,7.4],[1.5,7],[0,8.6],[-.6,6.2],[1,8.2]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const mid=vec3(0,2.2,7.4),cuts=[],ghosts=[];let boom=-1;
  D.props=()=>{if((D.t>=3&&D.t<30)||(D.t>=94&&D.t<122))shade_(.45);ghosts.forEach(g=>{after(g.pos,g.yaw,'gn_dash',8,g.a)});
    cuts.forEach(c=>{const age=D.t-c.at,w=boom>0?Math.max(0,.7-(D.t-boom)*.07):age<3?1:.26;lray(c.a,c.b,w,boom>0||age<3?1:.75)});};
  const cut=(t,i)=>{const g=i*2.399,h=((i*7)%11)/11*1.6-.8,r=3.6,c=Math.sqrt(1-h*h*.5),p=mid.add(Math.cos(g)*r*c,h*2.4,Math.sin(g)*r*c),q=mid.add(-Math.cos(g+.5)*r*c,-h*2.1,-Math.sin(g+.5)*r*c);
    if(p.y<.2)p.y=.2;if(q.y<.2)q.y=.2;cuts.push({a:p,b:q,at:t});return[p,q]};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   {const e=k=>k*k*(3-2*k);D.yaw=t<30?2.6:t<96?2.6+e((t-30)/66)*6.2832:2.6;D.pitch=t>=30&&t<96?.3:.2;D.zoom=t>=30&&t<96?1.55:1.6}
   if(t===3){me.alpha=0;shards(vec3(0,1,0),14)}
   if(t===20)mePose('gn_open');
   if(t>=20&&t<30){D.dark=(t-19)*.042;for(let i=0;i<4;i++){const g=i*1.57+t*.5,r=3.4-(t-20)*.3;S('SPARK',vec3(Math.cos(g)*r,1+i*.4,Math.sin(g)*r),GC,.7)}}
   if(t>=30&&t<118)D.dark=.42;
   if(t===30){D.flash=.7;shards(vec3(0,1,0),24,1.2);ringAt(me.pos,GC,5);hstreak(vec3(0,1,0),mid,GC,40)}
   // 敵を打ち上げる
   if(t>=32&&t<104)foes.forEach((f,i)=>{f.vel=vec3(0,0,0);f.pos=vec3(f.pos.x,Math.min(1.7,(t-31)*.2)+(i%3)*.35+Math.sin(t*.25+i)*.1,f.pos.z);if(t%5===i)f.hurt=6});
   // だんだん速くなる斬撃
   const rate=t<52?3:t<72?2:1;
   if(t>=34&&t<92&&t%rate===0){const n=t>=72?3:1;for(let k=0;k<n;k++){const[p,q]=cut(t,cuts.length);if(cuts.length%3===0&&ghosts.length<22){const gp=vec3(p.x,Math.max(0,p.y-1),p.z);ghosts.push({pos:gp,yaw:yawTo(gp,mid),a:.9})}}
     const f=foes[t%5];hhit(f.pos.add(Math.sin(t)*.4,1+Math.cos(t*1.3)*.4,0),GC,1.3);shake=Math.max(shake,t>=72?.9:.35)}
   // ギンが手前に戻って、指を鳴らす
   if(t===94){me.pos=vec3(0,0,2.4);me.yaw=180;mePose('gn_sheath');shards(me.pos.add(0,1,0),20);ringAt(me.pos,GC,3);D.flash=.5}
   if(t===106){mePose('gn_snap');S('SPARK',me.pos.add(-.4,2,-.3),GW,2.6)}
   if(t===118){boom=t;D.flash=1;D.dark=0;shake=2.8;hhit(mid,GW,13);ringAt(vec3(0,0,7.4),GC,13);ringAt(vec3(0,0,7.4),GW,9);shards(mid,80,4);
     for(let i=0;i<8;i++){const g=i*.785;D.streaks.push({a:mid,b:mid.add(Math.cos(g)*8,Math.sin(g)*6,0),col:GC,w:40,age:0})}
     ghosts.forEach(g=>shards(g.pos.add(0,1,0),6));ghosts.length=0;smashAll(vec3(0,0,7.4),1.6,1.4)}
   if(t===132){cuts.length=0;me.alpha=1;shards(me.pos.add(0,1,0),16);ringAt(me.pos,GC,2)}
   return t<150})}}];
