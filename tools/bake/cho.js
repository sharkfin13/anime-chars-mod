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
{me:0,solo:true,name:'パレット一筆',len:1.9,zoom:1.5,cam:[0,1.8,3.6],foes:[[-2.2,5],[0,5.8],[2.2,5],[-.9,7],[1.1,7.2]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const col=PCOL[paintNo%4],paint=[];let brush=null,a0=0,fade=1;
  const arc=(k,r)=>{const g=(-78+156*k)*Math.PI/180;return vec3(Math.sin(g)*r,1.5-Math.sin(k*Math.PI)*.5+(k-.5)*.6,Math.cos(g)*r)};
  D.props=()=>{paint.forEach(p=>{quad([p.a0,p.b0,p.b1,p.a1],hex(col),.85*fade);quad([p.m0,p.m1,p.m3,p.m2],'#ffffff',.55*fade)});
   if(brush){const{p,d}=brush;for(let i=0;i<9;i++)dbox(p.add(-d.x*(3.2-i*.3),-d.y*(3.2-i*.3),-d.z*(3.2-i*.3)),5,5,5,'#8a5a32');dbox(p.add(-d.x*.5,-d.y*.5,-d.z*.5),10,10,10,'#c8ccd8');for(let i=0;i<4;i++)dbox(p.add(d.x*i*.25,d.y*i*.25,d.z*i*.25),13-i*3,13-i*3,13-i*3,hex(col))}};
  const tip=k=>{const p=arc(k,6.4);return{p,d:p.subtract(vec3(0,1.4,0)).normalize()}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose(0);
   if(t<=5){brush=tip(0);brush.p=lerpV(vec3(0,4.5,1),brush.p,Math.min(1,t/4));D.dark=Math.min(.2,t*.05);if(t%2)inkSplat(brush.p,col,.3)}
   if(t>=6&&t<=11){const k=(t-6)/5,k0=Math.max(0,(t-7)/5);brush=tip(k);D.lines=.6;shake=Math.max(shake,.5);
     for(let i=0;i<3;i++){const u=k0+(k-k0)*i/3,v=k0+(k-k0)*(i+1)/3;paint.push({a0:arc(u,3.6),b0:arc(u,6.8),a1:arc(v,3.6),b1:arc(v,6.8),m0:arc(u,5),m1:arc(u,5.4),m2:arc(v,5),m3:arc(v,5.4)})}
     foes.forEach(f=>{if(Math.abs(yawTo(vec3(0,0,0),f.pos)-(78-156*k))<16&&f.fxAt!==-2){f.fxAt=-2;inkSplat(f.pos.add(0,1,0),col,.6)}})}
   if(t===12){D.lines=0;D.dark=0;brush=null}
   if(t===15){D.flash=.7;shake=2;foes.forEach(f=>{inkSplat(f.pos.add(0,1,0),col,1.6);f.fxAt=-1;hitFoe(f,vec3(0,0,0),.7,.8)});ringAt(vec3(0,0,5.5),col,9);for(let i=0;i<16;i++){const g=i*.39;S('DAB',vec3(Math.sin(g)*6,.1,Math.cos(g)*6),col,1.4)}}
   if(t>22)fade=Math.max(0,fade-.1);
   return t<38})}},
{me:0,solo:true,name:'切り取り',len:2.6,zoom:1.6,cam:[0,2,4],foes:[[-1.8,6],[0,6.8],[1.8,6]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let sel=null,cur=null,cut=0,win=null,sc=null;
  const HOME=foes.map(f=>f.pos);
  D.props=()=>{const t=D.t;if(sel)selbox(sel[0],sel[1],.05,sel[2],sel[3],t);if(cur)pointer(cur,.09);
   if(sc){const o=sc.p,w=.15+sc.open*.9;for(const s of[-1,1]){lray(o,o.add(1.6,s*w,0),.3);for(let k=0;k<10;k++){const g=k*.628;lray(o.add(-.45+Math.cos(g)*.35,-s*w*.6+Math.sin(g)*.35,0),o.add(-.45+Math.cos(g+.63)*.35,-s*w*.6+Math.sin(g+.63)*.35,0),.14)}}}
   if(win){const{p,w,h}=win;if(w>.1){quad([p.add(-w,-h,0),p.add(w,-h,0),p.add(w,h,0),p.add(-w,h,0)],'#dce6ff',.55);quad([p.add(-w,h,-.01),p.add(w,h,-.01),p.add(w,h+.4,-.01),p.add(-w,h+.4,-.01)],'#3060d0');dbox(p.add(-w+.25,h+.2,-.05),4,4,1,'#ff4050');selbox(p.x-w,p.x+w,p.y-h,p.y+h+.4,p.z-.03,t,'#3060d0')}}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose(1);
   if(t<=8){D.dark=Math.min(.35,t*.08);const k=Math.min(1,Math.max(0,(t-1)/6));sel=[-3,-3+6*k,.3+2.6*k,6.3];cur=vec3(-3+6*k,.3+2.6*k-.45,6)}
   if(t===9){D.flash=.35;cur=null;S('SPARK',vec3(3,2.9,6.3),0xFFFFFF,2)}
   if(t>=11&&t<=15){const x=-3.6+(t-11)*1.8;sc={p:vec3(x,1.4,5.8),open:t%2};hstreak(vec3(x-1.6,1.4,6),vec3(x+1,1.4,6),0xFFFFFF,26);sparks(vec3(x+1,1.4,6),6,PCOL[0]);shake=Math.max(shake,.5)}
   if(t===16){sc=null;D.flash=.7;shake=1.3;cut=1;sel=null;hstreak(vec3(-4,1.4,6),vec3(4,1.4,6),0x80B0FF,40)}
   if(t===17)win={p:vec3(3.4,3.4,5.05),w:.1,h:.1};
   if(t>=17&&t<=21){win.w=Math.min(1,(t-16)/3);win.h=win.w*.7}
   if(cut&&t>=17&&t<=23){const k=(t-17)/6,e=k*k,to=vec3(3.4,3.4,5);foes.forEach((f,i)=>{f.vel=vec3(0,0,0);f.pos=lerpV(HOME[i],to,e);f.scale=1-.92*e;f.yaw+=30});S('DAB',foes[1].pos.add(0,.6,0),0x80B0FF,.8)}
   if(t===24){foes.forEach(f=>f.gone=true);S('WINDOW',vec3(3.4,3.4,4.9),0xFFFFFF,2);D.dark=0}
   // もう一度使う: 自分の前に出す
   if(t===31){mePose(2);D.flash=.3}
   if(t>=31&&t<=35){const k=(t-31)/4;win.p=lerpV(vec3(3.4,3.4,5.05),vec3(0,1.7,3.8),k);win.w=1+k*1.4;win.h=win.w*.6}
   if(t===36){D.flash=.45;shake=.9;foes.forEach((f,i)=>{f.gone=false;f.scale=1;f.pos=vec3((i-1)*1.7,.5,3.6);f.vel=vec3(0,.15,.03);f.yaw=180;inkSplat(f.pos.add(0,1,0),0x80B0FF,.7);ringAt(f.pos,0x80B0FF,2.6)})}
   if(t>=40){win.w*=.6;win.h*=.6}
   return t<52})}},
{me:0,solo:true,name:'コピー&ペースト',len:1.8,zoom:1.6,cam:[0,2.4,4],foes:[[1.4,4.2]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let sel=false,cur=null;const C=[];const tar=foes[0];
  const src=vec3(-1.8,0,5.6),dst=tar.pos;tar.gone=true;
  D.props=()=>{const t=D.t;
   if(sel)selbox(sel.x-.6,sel.x+.6,.05,2.2,sel.z-.4,t,'#ff8ad8');if(cur)pointer(cur,.08);};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose(1);
   if(t<=5)cur=lerpV(vec3(0,3,5),src.add(.4,1.2,-.6),t/5);
   if(t===6){sel=src;S('SPARK',src.add(0,1.2,-.6),0xFF8AD8,1.6)}
   if(t>=9&&t<=15){sel=src;cur=lerpV(src,dst,(t-9)/6).add(.4,1.2,-.6)}
   if(t===16){mePose(2);sel=dst;cur=null;tar.gone=false;tar.pos=dst;tar.yaw=180;D.flash=.3;ringAt(dst,0xFF8AD8,3);S('WINDOW',dst.add(0,1.2,-.3),0xFFFFFF,1);for(let i=0;i<10;i++)S('DAB',dst.add(Math.sin(i*2)*.6,.2+i*.2,-.3),0xFF8AD8,.45)}
   if(t===24)sel=null;
   return t<36})}},
{me:0,solo:true,cutin:true,name:'虹色ガチャ',len:4,zoom:1.9,cam:[0,3,3.6],foes:[[-3,8],[3,8.4],[0,10.5]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';
  const rank=gRank,first=gFirst,RC=[0xC8C8D8,0x30A0FF,0xFFD020,0xFF40C0],land=vec3(0,0,6.4);let met=null,weapon=null,col=RC[first],rainbow=false,beam=0;
  const rb=i=>PCOL[i%4];
  D.props=()=>{const t=D.t;
   if(met){const c=hex(col);for(let x=-2;x<=2;x++)for(let y=-2;y<=2;y++)for(let z=-2;z<=2;z++){const d=x*x+y*y+z*z;if(d>7||d<3)continue;const g=t*.25,px=x*Math.cos(g)-z*Math.sin(g),pz=x*Math.sin(g)+z*Math.cos(g);dbox(met.add(px*.34,y*.34,pz*.34),6,6,6,(x+y+z&1)?c:(rainbow?hex(rb(x+y+z+t+12)):'#ffffff'))}}
   const c2=hex(col);if(beam>0){for(let i=0;i<4;i++){const g=i*1.57+t*.1,p=land.add(Math.cos(g)*beam*.9,0,Math.sin(g)*beam*.9);lray(p,p.add(0,11,0),.5*beam,.7,c2)}lray(land,land.add(0,11,0),1.6*beam,.8,c2)}
   if(weapon){const c=hex(col),ry=t*.14;const sword=['......XX','.....XCX','....XCWX','...XCWX.','X.XCWX..','XXCWX...','.XXX....','XB.XX...'];pixart(weapon,sword,.46,{X:'#1a1a26',C:c,W:'#ffffff',B:'#8a5a32'},vec3(-Math.cos(ry),0,Math.sin(ry)))}};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===6)mePose(3);
   if(t>=8&&t<52)D.dark=Math.min(.55,(t-7)*.08);
   // 空から光の筋が集まる
   if(t>=8&&t<22){const g=t*2.4;hstreak(vec3(Math.cos(g)*9,9+(t%3),6+Math.sin(g)*5),vec3(0,11,6.4),rb(t),16)}
   if(t>=20&&t<=46){const k=(t-20)/26;met=lerpV(vec3(-7,12,13),land.add(0,.8,0),k*k*.6+k*.4);if(t===34&&first!==rank){D.flash=.85;col=RC[rank];shake=1.5;hhit(met,col,6);ringAt(vec3(met.x,0,met.z),col,6)}
     if(rank===3&&t>=34)rainbow=true;const c=rainbow?rb(t):col;for(let i=0;i<3;i++)S('GLOW',met.add(-i*.5,i*.7,i*.4),i?c:0xFFFFFF,2.2-i*.4);S('SPARK',met.add(Math.sin(t)*1.4,Math.cos(t)*1.4,0),c,.8);hstreak(met.add(-1.6,2.6,1.5),met,c,70);shake=Math.max(shake,k*.8);D.lines=k*.8}
   if(t===47){met=null;D.lines=0;D.flash=1;D.dark=0;shake=2.8;col=RC[rank];const c=land.add(0,.8,0);boomAt(c,7,col);hhit(c,col,8);for(let i=0;i<3;i++)ringAt(land,rank===3?rb(i):col,6+i*3);hdust(land,34,1.4);smashAll(land,1.2,1.2);for(let i=0;i<24;i++){const g=i*.262;inkSplat(land.add(Math.cos(g)*3,.4+(i%4)*.5,Math.sin(g)*3),rank===3?rb(i):col,.4)}}
   if(t>=47&&t<54)beam=Math.max(0,1.4-(t-47)*.08);else if(t>=54)beam=Math.max(0,beam-.05);
   if(t>=52){weapon=land.add(0,1.2+Math.min(1,(t-52)/8)*1.6+Math.sin(t*.2)*.12,0);if(t%3===0){const g=t*.7;S('SPARK',weapon.add(Math.cos(g)*1.4,Math.sin(g*1.7),Math.sin(g)*1.4),rank===3?rb(t/3|0):col,.6)}}
   return t<80})}}];
