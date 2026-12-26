// ───── ハイセ (8bit ゲーム) ─────
const PU=0xC070FF,CY=0x30F0FF,MG=0xFF30D0,GN=0x40FF80;
const ART={down:['..XXX..','..XWX..','..XWX..','XXXWXXX','XWWWWWX','.XWWWX.','..XWX..','...X...'],
 btn:['..XXX..','.XCCCX.','XCWWCCX','XCWCCCX','XCCCCCX','.XCCCX.','..XXX..'],
 sword:['.........XXX','........XWCX','.......XWCX.','......XWCX..','.....XWCX...','.X..XWCX....','.XXXWCX.....','..XCCX......','..XXCXX.....','.XBX..XX....','XBX.........','XX..........'],
 hammer:['.XXXXXXXXXXX.','XCCCCCCCCCCCX','XCWWCCCCCCCCX','XCWCCCCCCCCCX','XCCCCCCCCCCCX','XCCCCCCCCCCCX','.XXXXXBXXXXX.','......BX.....','......BX.....','......BX.....','......BX.....','.....XXXX....'],
 fire:['....XX......','...XRRX.....','.X.XRRRX....','XRXRROOORX..','.XRROOYYORX.','XRROOYWWYORX','XRROYWWWYORX','.XROOYWYORX.','..XRROOORX..','...XXRRXX...']};
const PAL={X:'#181028',W:'#ffffff',C:'#c070ff',B:'#8a5a32',R:'#ff3020',O:'#ff9020',Y:'#ffe040'};
const pbits=(p,col,n=12,pow=1)=>{spawn(0,dust(col,1.6*Math.min(1.6,pow)),p,n,.35*pow,.12*pow);spawn(0,dust(0xFFFFFF,1),p,n/3|0,.25*pow,.1*pow)};
function wire(c,s,col,w=.08){const V=[];for(const x of[-s,s])for(const y of[-s,s])for(const z of[-s,s])V.push(c.add(x,y,z));for(const[a,b]of[[0,1],[2,3],[4,5],[6,7],[0,2],[1,3],[4,6],[5,7],[0,4],[1,5],[2,6],[3,7]]){const d=V[b].subtract(V[a]).normalize(),u=Math.abs(d.y)>.9?vec3(w,0,0):vec3(0,w,0);quad([V[a].add(-u.x,-u.y,-u.z),V[b].add(-u.x,-u.y,-u.z),V[b].add(u.x,u.y,u.z),V[a].add(u.x,u.y,u.z)],col)}}
const HACKED=(c,t)=>{base(c,t,{skin:'#80ffa0',shirt:'#10402a',arm:'#80ffa0',legs:'#0a2418',shoe:'#40ff80'});face(c,t,'#ffffff')};

const HAI=[
{me:4,solo:true,name:'コマンド',len:6.2,zoom:1.6,cam:[0,2.2,4],foes:[[-.6,4],[.6,4.4],[0,5.2]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let cmd=[],ball=null,sword=null,ham=null;
  D.props=()=>{const t=D.t;cmd.forEach((k,i)=>{const p=me.pos.add((i-(cmd.length-1)/2)*.9,3.1+Math.sin(t*.4+i)*.06,0);pixart(p,ART[k],.1,PAL)});
   if(ball)pixart(ball,ART.fire,.24,PAL);
   if(sword){const{p,g}=sword;pixart(p,ART.sword,.3,PAL,vec3(Math.cos(g),Math.sin(g),0),vec3(-Math.sin(g),Math.cos(g),0))}
   if(ham)pixart(ham.p,ART.hammer,ham.s,{...PAL,C:'#ffd030'})};
  const input=(t,a,b)=>{cmd=[a];D.flash=.15;pbits(me.pos.add(-.4,3.1,0),PU,6,.5)},second=b=>{cmd.push(b);D.flash=.25;pbits(me.pos.add(.4,3.1,0),CY,8,.6);ringAt(me.pos,PU,3)};
  const lift=(y,z)=>foes.forEach((f,i)=>{f.vel=vec3(0,0,0);f.pos=vec3((i-1)*.6,y+Math.sin(i*2)*.3,z+(i%2)*.4)});
  let fy=0,fz=4.4;
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   // ① ↓↓ 打ち上げ
   if(t===3)input(t,'down');if(t===7)second('down');
   if(t===10){mePose('s_upper');me.pos=vec3(0,0,3);D.lines=.6;hstreak(vec3(0,1,0),vec3(0,1,3),PU,40)}
   if(t===12){D.lines=0;shake=1.6;D.flash=.6;hstreak(vec3(0,0,3.6),vec3(0,5,4.4),CY,90);pbits(vec3(0,1.5,4),PU,30,1.6);hhit(vec3(0,1.4,4),CY,5);foes.forEach(f=>{f.fxAt=-1;hitFoe(f,me.pos,.05,.1)})}
   if(t>=12&&t<50){fy=Math.min(3,fy+(3.1-fy)*.25);lift(fy,4.6);if(t%3===0)spawn(0,dust(PU,1.4),vec3(Math.sin(t)*1.2,fy*.5,4.6),1,.05,0)}
   // ② ↓● 巨大ドット火の玉
   if(t===17){cmd=[];me.pos=vec3(0,0,0);mePose('s_cool')}if(t===20)input(t,'down');if(t===24)second('btn');
   if(t===27){mePose('s_point');D.dark=.3}
   if(t>=27&&t<=38){const k=(t-27)/11;ball=lerpV(vec3(0,1.6,1),vec3(0,3.8,4.6),k*k);pbits(ball,0xFF9020,6,.8);hstreak(vec3(0,1.6,1),ball,0xFF7010,50);S('GLOW',ball,0xFF6010,3)}
   if(t===39){ball=null;D.dark=0;D.flash=.8;shake=2;boomAt(vec3(0,3.8,4.6),5,0xFF7010);pbits(vec3(0,3.8,4.6),0xFFD040,30,1.8);foes.forEach(f=>{f.fxAt=-1;hitFoe(f,me.pos,.05,.1)});cmd=[]}
   // ③ ●● ドット大剣で突進
   if(t===43)input(t,'btn');if(t===47)second('btn');
   if(t>=48&&t<54){sword={p:me.pos.add(1,2.6,1),g:1.6-(t-48)*.1}}
   if(t===50){mePose('s_swipe');D.dark=.35}
   if(t>=54&&t<=57){const k=(t-53)/4,prev=me.pos;me.pos=vec3(0,k*2.2,k*5.4);sword={p:me.pos.add(.6,1,.8),g:1.6-k*3.4};D.lines=1;hstreak(prev.add(0,1,0),me.pos.add(0,1,0),PU,50)}
   if(t===58){D.lines=0;D.flash=.85;shake=2.2;const c=vec3(0,3,4.8);for(let i=0;i<3;i++){const g=.5+i*.35;D.streaks.push({a:c.add(-Math.cos(g)*4,-Math.sin(g)*3,0),b:c.add(Math.cos(g)*4,Math.sin(g)*3,0),col:i%2?CY:PU,w:44-i*10,age:0})}hhit(c,PU,7);pbits(c,CY,36,2);foes.forEach((f,i)=>{f.pos=vec3((i-1)*.8,.2,6+i%2*.5);hhit(f.pos.add(0,1,0),PU,2)})}
   if(t===60){sword=null;cmd=[]}
   // ④ 必殺: 空からドットハンマー
   if(t>=64&&t<76){me.pos=vec3(0,Math.max(0,me.pos.y-.4),Math.max(0,me.pos.z-.8));D.dark=Math.min(.45,(t-63)*.06);cmd=['down','down','btn']}
   if(t===66)mePose('s_enter');
   if(t>=68&&t<=84)ham={p:vec3(0,9-Math.min(1,Math.max(0,(t-77)/6))**2*7.4,6.2),s:.16+Math.min(1,(t-68)/8)*.22};
   if(t>=77&&t<84){D.lines=1;hstreak(vec3(0,11,6.2),ham.p,CY,120)}
   if(t===84){D.lines=0;D.dark=0;D.flash=1;shake=2.8;const c=vec3(0,.6,6.2);boomAt(c,8,PU);hhit(c,0xFFFFFF,8);ringAt(c,PU,11);ringAt(c,CY,7);hdust(vec3(0,0,6.2),36,1.5);pbits(c,MG,40,2.6);smashAll(c,1.4,1.3);cmd=[]}
   if(t>=92&&ham){ham=null;pbits(vec3(0,1.6,6.2),0xFFD030,30,2)}
   return t<118})}},
{me:4,solo:true,name:'バグ',len:5,zoom:1.6,cam:[0,2.2,4],foes:[[-2.6,6.4],[-.9,6],[.9,6.4],[2.6,6]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let bug=false,boxes=[];
  D.props=()=>{const t=D.t;if(!bug)return;foes.forEach((f,i)=>{if(f.gone)return;for(const[dx,col]of[[-.35,MG],[.35,CY]]){humanoid(f.pos.add(dx*(1+Math.sin(t+i)),0,.05),f.yaw,(c,q)=>{const s=hex(col);base(c,q,{skin:s,shirt:s,arm:s,legs:s,shoe:s})},null,.35,false,f.scale)}wire(f.pos.add(0,1*(f.scale||1),0),1.05*(f.scale||1),(t+i)%4<2?hex(CY):hex(MG),.04)});
   boxes.forEach((b,i)=>{const s=b.s;for(let x=0;x<2;x++)for(let y=0;y<2;y++)dbox(b.p.add(x*s/16,y*s/16,0),s,s,s,(x+y)&1?'#101014':'#f020e0')})};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose('s_type');
   if(t<14){D.cmd=[' '];D.cmd=['> inject bug'.slice(0,t)];if(t%2)pbits(me.pos.add(0,1.2,.8),PU,4,.4)}
   if(t===14){mePose('s_enter');bug=true;D.flash=.6;shake=1.4;D.glitch=1;D.dark=.3;ringAt(me.pos,MG,8);D.cmd.push('ERROR ERROR')}
   if(t>14&&t<70){D.glitch=t%9<3?1:.25;if(t%3===0){boxes=Array.from({length:9},(_,i)=>({p:vec3(Math.sin(t*1.3+i*2.1)*4,.2+((t+i*7)%9)*.45,6+Math.cos(t+i*1.7)*2),s:3+(t+i)%4*2}));const f=foes[t%4];hhit(f.pos.add(0,1,0),t%2?CY:MG,1.4)}
     const k=Math.min(1,(t-14)/30);foes.forEach(f=>f.vel=vec3(0,0,0));const[A,B,C,E]=foes;
     A.pos=vec3(A.home.x+(t%3-1)*.08,-1.3*k,A.home.z);                       // めり込む
     B.pos=vec3(B.home.x,k*k*7,B.home.z+k*3);B.yaw+=34*k;                     // 飛んでいく
     C.scale=1+1.6*k+(t%5===0?.4:0);                                          // 大きくなる
     E.scale=1-.7*k;E.pos=vec3(E.home.x+Math.sin(t*2.6)*.4*k,0,E.home.z)}     // 小さくなる
   if(t===56){mePose('s_cool');D.cmd.push('crash...')}
   if(t===70){bug=false;boxes=[];D.glitch=0;D.dark=0;D.flash=1;shake=2.6;foes.forEach((f,i)=>{const p=f.pos.add(0,1,0);pbits(p,i%2?CY:MG,34,2);boomAt(p,3,PU);hhit(p,0xFFFFFF,3)});foes.forEach(f=>{f.scale=1;f.pos=vec3(f.home.x,Math.max(0,f.pos.y),f.home.z);f.fxAt=-1;hitFoe(f,vec3(f.home.x,0,f.home.z-1),.6,1)})}
   if(t===86)D.cmd=[];
   return t<96})}},
{me:4,solo:true,name:'ハック',len:5.6,zoom:1.7,cam:[0,2.6,4],foes:[[0,6],[-3,8.4],[3,8]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';const f=foes[0];let win=0,hacked=null,cur=false,link=0;
  D.props=()=>{const t=D.t,c=f.pos.add(0,1,0);
   if(win>0)for(let i=0;i<4;i++){const g=i*1.57+t*.09,p=c.add(Math.cos(g)*2.1*win,.5+(i%2)*.8,Math.sin(g)*1.2*win),w=.65*win,h=.45*win;quad([p.add(-w,-h,0),p.add(w,-h,0),p.add(w,h,0),p.add(-w,h,0)],'#08301c',.7);quad([p.add(-w,h,0),p.add(w,h,0),p.add(w,h+.14,0),p.add(-w,h+.14,0)],'#40ff80');for(let r=0;r<4;r++){const l=((t*3+r*7+i*5)%11)/11;quad([p.add(-w+.1,h-.2-r*.2,-.01),p.add(-w+.1+(w*1.7)*l,h-.2-r*.2,-.01),p.add(-w+.1+(w*1.7)*l,h-.11-r*.2,-.01),p.add(-w+.1,h-.11-r*.2,-.01)],'#80ffb0')}}
   if(link>0)for(let i=0;i<14;i++){const k=((t*.06+i/14)%1),p=lerpV(me.pos.add(0,1.3,.5),c,k*link,Math.sin(i)*.8);dbox(p,3,3,3,i%2?'#40ff80':'#e0ffe8')}
   if(hacked)humanoid(hacked.pos,hacked.yaw,HACKED,poseNow(hacked.pose,hacked.at),1,false,hacked.s);
   if(cur){const h=(hacked?hacked.pos:f.pos).add(0,(hacked?hacked.s:1)*2.3+Math.sin(t*.3)*.15,0);pixart(h,ART.down,.13,{X:'#06281a',W:'#40ff80'})}};
  const set=(p)=>{hacked.pose=p;hacked.at=time};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   if(t===1)mePose('s_point');
   if(t<34)D.dark=Math.min(.4,t*.03);
   if(t>=4)win=hacked?Math.max(0,win-.2):Math.min(1,(t-3)/6);
   if(t===8){mePose('s_type');D.cmd=['> scan target']}
   if(t>=12&&t<30){link=Math.min(1,(t-11)/8);f.glow=2;if(t%4===0){hhit(f.pos.add(0,1,0),GN,1.3);ringAt(f.pos,GN,2+(t%8)*.2)}if(t===20)D.cmd.push('hacking... 50%')}
   if(t===30){mePose('s_enter');D.cmd.push('ACCESS OK')}
   if(t===34){link=0;D.dark=0;D.flash=.8;shake=1.6;f.gone=true;hacked={pos:f.pos,yaw:180,s:1,pose:'h_ready',at:time};cur=true;pbits(f.pos.add(0,1,0),GN,36,1.8);ringAt(f.pos,GN,7)}
   if(t>34&&t<46){hacked.s=1+Math.min(1,(t-34)/10)*1.2;hacked.yaw=180-Math.min(1,(t-38)/6>0?(t-38)/6:0)*180;if(t%2===0)pbits(hacked.pos.add(0,hacked.s,0),GN,5,1)}
   if(t===48){mePose('s_point')}
   const punch=(at,i)=>{const o=foes[i],to=o.pos.add(i===1?.9:-.9,0,-.8);if(t>=at&&t<at+8){const prev=hacked.pos;hacked.pos=lerpV(hacked.pos,to,.4);hacked.yaw=yawTo(hacked.pos,o.pos);hstreak(prev.add(0,2,0),hacked.pos.add(0,2,0),GN,40)}if(t===at+5)set('s_upper');if(t===at+8){D.flash=.5;shake=2.2;const p=o.pos.add(0,1,0);boomAt(p,4,GN);hhit(p,GN,5);pbits(p,GN,24,1.6);o.fxAt=-1;hitFoe(o,hacked.pos,1.3,1.1)}};
   if(t===50)set('s_swipe');punch(50,1);if(t===66)set('s_swipe');punch(66,2);
   if(t>=80&&t<90){const prev=hacked.pos;hacked.pos=lerpV(hacked.pos,vec3(1.8,0,2),.3);hacked.yaw=yawTo(prev,hacked.pos);if(t===86){set('s_cool');mePose('s_cool');D.cmd.push('ally: ON')}}
   if(t===89)hacked.yaw=0;
   return t<108})}},
{me:4,solo:true,cutin:true,name:'完全攻略',len:7.6,zoom:1.9,cam:[0,2.8,3.6],foes:[[-2.4,6.4],[-.8,8],[.9,6.6],[2.5,8.2]],
 run(){hireStage();me.pos=vec3(0,0,0);poseId='h_ready';let grid=0,hp=[0,0,0,0],show=false,sword=null,clear=0,coins=[],from=null,to=null;
  D.props=()=>{const t=D.t;
   if(grid>0){const Z0=6.8;for(let i=-6;i<=6;i+=2){quad([vec3(i-.04,.03,Z0-6*grid),vec3(i+.04,.03,Z0-6*grid),vec3(i+.04,.03,Z0+6*grid),vec3(i-.04,.03,Z0+6*grid)],'#c070ff',.9);quad([vec3(-6*grid,.03,Z0+i-.04),vec3(6*grid,.03,Z0+i-.04),vec3(6*grid,.03,Z0+i+.04),vec3(-6*grid,.03,Z0+i+.04)],'#30f0ff',.9)}
    for(const x of[-6,6])for(const z of[1,12.6])for(let y=0;y<6*grid;y++)dbox(vec3(x,y*.6+.3,z),7,7,7,y%2?'#c070ff':'#30f0ff')}
   if(show&&!globalThis.NOHP)foes.forEach((f,i)=>{if(f.gone)return;const p=f.pos.add(0,2.5,0),w=.65,v=hp[i];quad([p.add(-w-.06,-.1,0),p.add(w+.06,-.1,0),p.add(w+.06,.18,0),p.add(-w-.06,.18,0)],'#181028');if(v>0)quad([p.add(w,-.04,-.25),p.add(w-2*w*v,-.04,-.25),p.add(w-2*w*v,.12,-.25),p.add(w,.12,-.25)],v>.5?'#40e040':v>.25?'#ffd020':'#ff3020')});
   if(sword){const g=-2.35;pixart(sword.p,ART.sword,sword.s,{...PAL,C:'#30f0ff'},vec3(Math.cos(g),Math.sin(g),0),vec3(-Math.sin(g),Math.cos(g),0))}
   coins.forEach(c=>{const w=Math.abs(Math.cos(t*.4+c.g))*.18+.02;quad([c.p.add(-w,-.18,0),c.p.add(w,-.18,0),c.p.add(w,.18,0),c.p.add(-w,.18,0)],'#ffd030')});
   if(clear>0)pixart(vec3(0,4.6,6),['XXX.X...XXX..X..XX..X','X...X...X...X.X.X.X.X','X...X...XXX.XXX.XX..X','X...X...X...X.X.X.X..','XXX.XXX.XXX.X.X.X.X.X'],.24*clear,{X:(t%4<2?'#ffe040':'#ffffff')})};
  Tasks.run(a=>{const t=D.t=a+1;hdecay();me.vel=vec3(0,0,0);
   for(const c of coins){c.p=c.p.add(c.v.x,c.v.y,c.v.z);c.v=c.v.add(0,-.025,0);if(c.p.y<.2){c.p=vec3(c.p.x,.2,c.p.z);c.v=vec3(0,0,0)}}
   if(t===20)mePose('s_warm');
   if(t>=22&&t<132)D.dark=Math.min(.42,(t-21)*.05);
   if(t>=24)grid=t<132?Math.min(1,(t-23)/10):Math.max(0,grid-.07);
   if(t>=28&&t<36){const i=(t-28)/2|0;show=true;hp[i]=Math.min(1,((t-28)%2+1)/2);if(t%2===0){hhit(foes[i].pos.add(0,2.5,0),PU,1.2)}}
   if(t===36){hp=[1,1,1,1];mePose('s_type');D.cmd=['> target: ALL','> ATK x3']}
   // 連続斬り: 敵の横へすべりこんで、止まって一発ずつ (6発)
   if(t>=44&&t<92){const n=(t-44)/8|0,ph=(t-44)%8,i=n%4,f=foes[i],side=n%2?1.2:-1.2;
     if(ph===0){from=me.pos;to=vec3(f.pos.x+side,0,f.pos.z-.9)}
     if(ph<=2){const prev=me.pos;me.pos=lerpV(from,to,[.5,.85,1][ph]);hstreak(prev.add(0,1,0),me.pos.add(0,1,0),PU,30);me.yaw=yawTo(me.pos,f.pos)}
     if(ph===1)mePose(['s_swipe','s_kick','s_spin','s_upper','s_swipe','s_kick'][n]);
     if(ph===4){const p=f.pos.add(0,1,0);D.streaks.push({a:p.add(-1.4,n%3-1,0),b:p.add(1.4,1-n%3,0),col:n%2?CY:PU,w:30,age:0});hhit(p,n%2?CY:PU,2.8);pbits(p,PU,16,1);hp[i]=Math.max(.06,hp[i]-.36);f.fxAt=-1;hitFoe(f,me.pos,.02,.12);shake=Math.max(shake,.9)}
     D.lines=.4}
   foes.forEach(f=>{if(t>=44&&t<116){f.vel=vec3(f.vel.x*.3,f.vel.y,f.vel.z*.3)}});
   // 空からの大剣
   if(t===93){from=me.pos;D.lines=0;pbits(me.pos.add(0,1,0),PU,16,1)}
   if(t>=93&&t<=96){const prev=me.pos;me.pos=lerpV(from,vec3(0,0,1.4),(t-92)/4);me.yaw=0;hstreak(prev.add(0,1,0),me.pos.add(0,1,0),PU,30)}
   if(t===97)mePose('s_enter');
   if(t>=98&&t<=116){const k=Math.min(1,Math.max(0,(t-110)/5));sword={p:vec3(0,9.5-k*k*7,7.4),s:.12+Math.min(1,(t-98)/9)*.34};D.lines=k;if(k)hstreak(vec3(0,12,7.4),sword.p,CY,150);else if(t%2===0){const g=t*1.3;spawn(0,dust(CY,1.4),sword.p.add(Math.cos(g)*3,Math.sin(g)*3,0),1,.05,0)}}
   if(t===116){D.lines=0;D.flash=1;shake=2.8;mePose('s_final');const c=vec3(0,.8,7.4);boomAt(c,9,PU);hhit(c,0xFFFFFF,10);ringAt(c,CY,12);ringAt(c,PU,8);hdust(vec3(0,0,7.4),40,1.6);hp=[0,0,0,0];foes.forEach(f=>{f.fxAt=-1;hitFoe(f,c,.5,.8)})}
   if(t===126){sword=null;D.flash=.6;shake=1.6;foes.forEach((f,i)=>{const p=f.pos.add(0,1,0);pbits(p,i%2?CY:PU,30,1.8);for(let k=0;k<7;k++){const g=k*.9+i;coins.push({p,g,v:vec3(Math.cos(g)*.09,.2+(k%3)*.07,Math.sin(g)*.09)})}f.gone=true});show=false}
   if(t===132){mePose('s_cool');D.cmd.push('STAGE CLEAR')}
   if(t>=132){clear=Math.min(1,(t-131)/4);if(t%5===0){const g=t;pbits(vec3(Math.sin(g)*3,3+Math.cos(g),6),[PU,CY,MG,0xFFD030][t/5%4],14,1.2)}}
   return t<162})}}];
// 画面のグリッチ (バグ用)
const overlayBase=duoOverlay;
duoOverlay=function(){const g=D.glitch||0;if(g>0){ctx.save();ctx.setTransform(1,0,0,1,0,0);const k=cv.height/480;for(let i=0;i<14*g;i++){const y=((tickNo*97+i*131)%470)*k,h=(6+(i*13)%22)*k,dx=(((tickNo*53+i*71)%90)-45)*g*k;ctx.drawImage(cv,0,y,cv.width,h,dx,y,cv.width,h);if(i%4===0){ctx.fillStyle=i%8?'rgba(255,48,208,.25)':'rgba(48,240,255,.25)';ctx.fillRect(0,y,cv.width,h/2)}}ctx.restore()}overlayBase()};
