// ───── チョコ (絵の具と画面操作) ─────
// ドット絵を板の面に並べて描く (u=右, v=上)
function pixart(c,rows,cell,cols,u=vec3(-1,0,0),v=vec3(0,1,0),alpha=1){const h=rows.length,w=rows[0].length;
 const at=(x,y)=>c.add(u.x*(x-w/2)*cell+v.x*(h/2-y)*cell,u.y*(x-w/2)*cell+v.y*(h/2-y)*cell,u.z*(x-w/2)*cell+v.z*(h/2-y)*cell);
 rows.forEach((r,y)=>{for(let x=0;x<w;x++){const col=cols[r[x]];if(col)quad([at(x,y),at(x+1,y),at(x+1,y+1),at(x,y+1)],col,alpha)}})}
const PCOL=[0xFF4050,0xFFD020,0x40D860,0x3090FF];
const CURSOR=['X.......','XX......','XWX.....','XWWX....','XWWWX...','XWWWWX..','XWWXXXX.','XWXWX...','XX.XWX..','....XX..'];
const pointer=(p,cell)=>pixart(p,CURSOR,cell,{X:'#101018',W:'#ffffff'});
// 点線の選択わく (手前向きの四角)
function selbox(x0,x1,y0,y1,z,t,col='#ffffff'){const seg=(a,b)=>{const L=b.distanceTo(a),n=Math.max(2,Math.round(L/.3));for(let i=0;i<n;i++){const k=(i+(t*.12%1))/n,k2=Math.min(1,k+.55/n);if(k<1)lray(lerpV(a,b,k),lerpV(a,b,k2),.13)}};
 const A=vec3(x0,y0,z),B=vec3(x1,y0,z),C=vec3(x1,y1,z),E=vec3(x0,y1,z);seg(A,B);seg(B,C);seg(C,E);seg(E,A);for(const p of[A,B,C,E])dbox(p,4,4,4,col)}
const inkSplat=(p,col,pow=1)=>{S('IMPACT',p,col,2.4*pow);for(let i=0;i<14*pow;i++){const g=i*2.4,r=.3+(i%5)*.25*pow;S(i%3?'DROP':'DAB',p.add(Math.cos(g)*r,Math.sin(i*1.7)*r,Math.sin(g)*r*.6),col,.45+(i%4)*.15)}};
const PINK=(c,t)=>{base(c,t,{skin:'#ffd0f0',shirt:'#ff8ad8',arm:'#ff8ad8',legs:'#c05aa8',shoe:'#804070'});face(c,t,'#ffffff')};

const CHO=[
{me:0,solo:true,name:'パレット一筆',len:3.6,zoom:1.5,cam:[0,1.8,3.6],foes:[[-2.2,5],[0,5.8],[2.2,5],[-.9,7],[1.1,7.2]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const col=PCOL[paintNo%4],paint=[];let brush=null,a0=0,fade=1;
  const arc=(k,r)=>{const g=(-78+156*k)*Math.PI/180;return vec3(Math.sin(g)*r,1.5-Math.sin(k*Math.PI)*.5+(k-.5)*.6,Math.cos(g)*r)};
  D.props=()=>{paint.forEach(p=>{quad([p.a0,p.b0,p.b1,p.a1],hex(col),.85*fade);quad([p.m0,p.m1,p.m3,p.m2],'#ffffff',.55*fade)});
   if(brush){const{p,d}=brush;for(let i=0;i<9;i++)dbox(p.add(-d.x*(3.2-i*.3),-d.y*(3.2-i*.3),-d.z*(3.2-i*.3)),5,5,5,'#8a5a32');dbox(p.add(-d.x*.5,-d.y*.5,-d.z*.5),10,10,10,'#c8ccd8');for(let i=0;i<4;i++)dbox(p.add(d.x*i*.25,d.y*i*.25,d.z*i*.25),13-i*3,13-i*3,13-i*3,hex(col))}};
  const tip=k=>{const p=arc(k,6.4);return{p,d:p.subtract(vec3(0,1.4,0)).normalize()}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose(0);
   if(t<=9){brush=tip(0);brush.p=lerpV(vec3(0,4.5,1),brush.p,Math.min(1,t/7));D.dark=Math.min(.2,t*.03);if(t%2)inkSplat(brush.p,col,.3)}
   if(t>=10&&t<=18){const k=(t-10)/8,k0=Math.max(0,(t-11)/8);brush=tip(k);D.lines=.6;shake=Math.max(shake,.5);
     for(let i=0;i<3;i++){const u=k0+(k-k0)*i/3,v=k0+(k-k0)*(i+1)/3;paint.push({a0:arc(u,3.6),b0:arc(u,6.8),a1:arc(v,3.6),b1:arc(v,6.8),m0:arc(u,5),m1:arc(u,5.4),m2:arc(v,5),m3:arc(v,5.4)})}
     foes.forEach(f=>{if(Math.abs(yawTo(vec3(0,0,0),f.pos)-(78-156*k))<16&&f.fxAt!==-2){f.fxAt=-2;inkSplat(f.pos.add(0,1,0),col,.6)}})}
   if(t===19){D.lines=0;D.dark=0;brush=null}
   if(t===28){D.flash=.7;shake=2;foes.forEach(f=>{inkSplat(f.pos.add(0,1,0),col,1.6);f.fxAt=-1;hitFoe(f,vec3(0,0,0),.7,.8)});ringAt(vec3(0,0,5.5),col,9);for(let i=0;i<16;i++){const g=i*.39;S('DAB',vec3(Math.sin(g)*6,.1,Math.cos(g)*6),col,1.4)}}
   if(t>40)fade=Math.max(0,fade-.06);
   return t<70})}},
{me:0,solo:true,name:'切り取り',len:5,zoom:1.6,cam:[0,2,4],foes:[[-1.8,6],[0,6.8],[1.8,6]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let sel=null,cur=null,cut=0,win=null,sc=null;
  const HOME=foes.map(f=>f.pos);
  D.props=()=>{const t=D.t;if(sel)selbox(sel[0],sel[1],.05,sel[2],sel[3],t);if(cur)pointer(cur,.09);
   if(sc){const o=sc.p,w=.15+sc.open*.9;for(const s of[-1,1]){lray(o,o.add(1.6,s*w,0),.3);for(let k=0;k<10;k++){const g=k*.628;lray(o.add(-.45+Math.cos(g)*.35,-s*w*.6+Math.sin(g)*.35,0),o.add(-.45+Math.cos(g+.63)*.35,-s*w*.6+Math.sin(g+.63)*.35,0),.14)}}}
   if(win){const{p,w,h}=win;if(w>.1){quad([p.add(-w,-h,0),p.add(w,-h,0),p.add(w,h,0),p.add(-w,h,0)],'#dce6ff',.55);quad([p.add(-w,h,-.01),p.add(w,h,-.01),p.add(w,h+.4,-.01),p.add(-w,h+.4,-.01)],'#3060d0');dbox(p.add(-w+.25,h+.2,-.05),4,4,1,'#ff4050');selbox(p.x-w,p.x+w,p.y-h,p.y+h+.4,p.z-.03,t,'#3060d0')}}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose(1);
   if(t<=16){D.dark=Math.min(.35,t*.04);const k=Math.min(1,Math.max(0,(t-4)/12));sel=[-3,-3+6*k,.3+2.6*k,6.3];cur=vec3(-3+6*k,.3+2.6*k-.45,6)}
   if(t===17){D.flash=.4;cur=null;S('SPARK',vec3(3,2.9,6.3),0xFFFFFF,2)}
   if(t>=20&&t<=30){sc={p:vec3(-4.6+(t-20)*.86,1.3,5.8),open:t%4<2?1:0};if(t%4===2){shake=.6;const p=vec3(sc.p.x+1,1.3,6);hstreak(p.add(-1,0,0),p.add(1,0,0),0xFFFFFF,22);sparks(p,8,PCOL[0])}}
   if(t===31){sc=null;D.flash=.8;shake=1.4;cut=1;sel=null}
   if(cut&&t>=31&&t<=42){const k=(t-31)/11,e=k*k,to=vec3(3.4,3.4,5);foes.forEach((f,i)=>{f.vel=vec3(0,0,0);f.pos=lerpV(HOME[i],to,e);f.scale=1-.92*e;f.yaw+=24});S('DAB',foes[1].pos.add(0,.6,0),0x80B0FF,.8)}
   if(t===32)win={p:vec3(3.4,3.4,5.05),w:.1,h:.1};
   if(t>=32&&t<=38){win.w=Math.min(1,(t-31)/5);win.h=win.w*.7}
   if(t===43){foes.forEach(f=>f.gone=true);S('WINDOW',vec3(3.4,3.4,4.9),0xFFFFFF,2);D.dark=0}
   // もう一度使う: 自分の前に出す
   if(t===56){mePose(2);D.flash=.35}
   if(t>=56&&t<=62){const k=(t-56)/6;win.p=lerpV(vec3(3.4,3.4,5.05),vec3(0,1.7,3.8),k);win.w=1+k*1.4;win.h=win.w*.6}
   if(t===64||t===68||t===72){const i=(t-64)/4,f=foes[i];f.gone=false;f.scale=1;f.pos=vec3((i-1)*1.7,.8,3.6);f.vel=vec3(0,.2,.05);f.yaw=180;inkSplat(f.pos.add(0,1,0),0x80B0FF,.9);ringAt(f.pos,0x80B0FF,3);shake=.8;D.flash=.25}
   if(t>=78){win.w*=.7;win.h*=.7}
   return t<95})}},
{me:0,solo:true,name:'コピー&ペースト',len:4.6,zoom:1.6,cam:[0,2.4,4],foes:[[0,8]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let sel=false,cur=null;const C=[];const tar=foes[0];
  D.props=()=>{const t=D.t;if(sel)selbox(tar.pos.x-.8,tar.pos.x+.8,.05,2.4,tar.pos.z-.4,t,'#ff8ad8');if(cur)pointer(cur,.08);
   C.forEach(c=>{if(c.a<=0)return;humanoid(c.pos,c.yaw,PINK,null,c.a,false,c.s);if(c.land>0){selbox(c.pos.x-.55,c.pos.x+.55,.05,2.1,c.pos.z,t,'#ff8ad8')}})};
  const spots=[[-3.6,3.6],[3.6,3.6],[-2.2,2.4],[2.2,2.4],[-4.2,5.6],[4.2,5.6]];
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);C.forEach(c=>{if(c.land>0)c.land--});
   if(t===1)mePose(1);
   if(t<12){D.dark=Math.min(.3,t*.04);cur=lerpV(vec3(2,3.5,7),tar.pos.add(.4,1.2,-.6),Math.min(1,t/9))}
   if(t===10){sel=true;hhit(tar.pos.add(0,1,-.5),0xFF8AD8,2)}
   if(t===16){mePose(2);cur=null;D.flash=.5;ringAt(tar.pos,0xFF8AD8,4);for(let i=0;i<12;i++)S('DAB',tar.pos.add(Math.sin(i)*.6,.3+i*.15,-.4),0xFF8AD8,.6)}
   if(t>=20&&t<=40&&(t-20)%4===0){const i=(t-20)/4,[x,z]=spots[i],to=vec3(x,0,z);C.push({pos:vec3(x,6,z),to,yaw:yawTo(to,tar.pos),a:.95,s:1,land:0,at:t});hstreak(tar.pos.add(0,1.5,0),to.add(0,4,0),0xFF8AD8,18)}
   C.forEach(c=>{const k=t-c.at;if(k>0&&k<=4){c.pos=vec3(c.to.x,6*(1-(k/4)**2),c.to.z);if(k===4){c.land=10;shake=.9;D.flash=Math.max(D.flash,.2);inkSplat(c.to.add(0,.3,0),0xFF8AD8,.8);ringAt(c.to,0xFF8AD8,3);hdust(c.to,10,.7)}}});
   if(t===46)sel=false;
   if(t>=50&&t<=60){D.lines=.6;C.forEach((c,i)=>{const prev=c.pos;c.pos=lerpV(c.pos,tar.pos.add((i%3-1)*.6,0,i%2?-.7:.6),.3);if(t%2===0)hstreak(prev.add(0,1,0),c.pos.add(0,1,0),0xFF8AD8,16)})}
   if(t===61){D.lines=0;D.dark=0;D.flash=.8;shake=2.2;const p=tar.pos.add(0,1,0);inkSplat(p,0xFF8AD8,2.4);hhit(p,0xFF8AD8,6);ringAt(tar.pos,0xFF8AD8,7);tar.fxAt=-1;hitFoe(tar,vec3(0,0,0),1.2,1.1)}
   return t<92})}},
{me:0,solo:true,cutin:true,name:'虹色ガチャ',len:7,zoom:1.9,cam:[0,3,3.6],foes:[[-3,8],[3,8.4],[0,10.5]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';
  const rank=gRank,first=gFirst,RC=[0xC8C8D8,0x30A0FF,0xFFD020,0xFF40C0],land=vec3(0,0,6.4);let met=null,weapon=null,col=RC[first],rainbow=false,beam=0;
  const rb=i=>PCOL[i%4];
  D.props=()=>{const t=D.t;
   if(met){const c=hex(col);for(let x=-2;x<=2;x++)for(let y=-2;y<=2;y++)for(let z=-2;z<=2;z++){const d=x*x+y*y+z*z;if(d>7||d<3)continue;const g=t*.25,px=x*Math.cos(g)-z*Math.sin(g),pz=x*Math.sin(g)+z*Math.cos(g);dbox(met.add(px*.34,y*.34,pz*.34),6,6,6,(x+y+z&1)?c:(rainbow?hex(rb(x+y+z+t+12)):'#ffffff'))}}
   const c2=hex(col);if(beam>0){for(let i=0;i<4;i++){const g=i*1.57+t*.1,p=land.add(Math.cos(g)*beam*.9,0,Math.sin(g)*beam*.9);lray(p,p.add(0,11,0),.5*beam,.7,c2)}lray(land,land.add(0,11,0),1.6*beam,.8,c2)}
   if(weapon){const c=hex(col),ry=t*.14;const sword=['......XX','.....XCX','....XCWX','...XCWX.','X.XCWX..','XXCWX...','.XXX....','XB.XX...'];pixart(weapon,sword,.46,{X:'#1a1a26',C:c,W:'#ffffff',B:'#8a5a32'},vec3(-Math.cos(ry),0,Math.sin(ry)))}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===20)mePose(3);
   if(t>=22&&t<84)D.dark=Math.min(.55,(t-21)*.05);
   // 空から光の筋が集まる
   if(t>=24&&t<46){const g=t*2.4;hstreak(vec3(Math.cos(g)*9,9+(t%3),6+Math.sin(g)*5),vec3(0,11,6.4),rb(t),16)}
   if(t>=44&&t<=76){const k=(t-44)/32;met=lerpV(vec3(-7,12,13),land.add(0,.8,0),k*k*.6+k*.4);if(t===60&&first!==rank){D.flash=.85;col=RC[rank];shake=1.5;hhit(met,col,6);ringAt(vec3(met.x,0,met.z),col,6)}
     if(rank===3&&t>=60)rainbow=true;const c=rainbow?rb(t):col;for(let i=0;i<3;i++)S('GLOW',met.add(-i*.5,i*.7,i*.4),i?c:0xFFFFFF,2.2-i*.4);S('SPARK',met.add(Math.sin(t)*1.4,Math.cos(t)*1.4,0),c,.8);hstreak(met.add(-1.6,2.6,1.5),met,c,70);shake=Math.max(shake,k*.8);D.lines=k*.8}
   if(t===77){met=null;D.lines=0;D.flash=1;D.dark=0;shake=2.8;col=RC[rank];const c=land.add(0,.8,0);boomAt(c,7,col);hhit(c,col,8);for(let i=0;i<3;i++)ringAt(land,rank===3?rb(i):col,6+i*3);hdust(land,34,1.4);smashAll(land,1.2,1.2);for(let i=0;i<24;i++){const g=i*.262;inkSplat(land.add(Math.cos(g)*3,.4+(i%4)*.5,Math.sin(g)*3),rank===3?rb(i):col,.4)}}
   if(t>=77&&t<84)beam=Math.max(0,1.4-(t-77)*.08);else if(t>=84)beam=Math.max(0,beam-.05);
   if(t>=86){weapon=land.add(0,1.2+Math.min(1,(t-86)/14)*1.6+Math.sin(t*.2)*.12,0);if(t%3===0){const g=t*.7;S('SPARK',weapon.add(Math.cos(g)*1.4,Math.sin(g*1.7),Math.sin(g)*1.4),rank===3?rb(t/3|0):col,.6)}}
   return t<140})}}];
