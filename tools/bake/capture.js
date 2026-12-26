let cap=null,noFoe=false,gRank=0,gFirst=0;
const rgb=c=>{if(typeof c==='number')return c;if(c[0]==='#')return parseInt(c.slice(1),16);const m=c.match(/\d+/g);return m[0]<<16|m[1]<<8|+m[2]};
quad=function(pts,color,alpha=1){if(cap&&cap.draw&&alpha>0.02)cap.quads.push({p:pts,c:rgb(color),a:alpha})};
// カメラはゲームごとに違うので、箱は6面すべて残す
cube=function(tf,x,y,z,w,h,d,color,alpha=1){for(const f of FACES)quad(f.slice(0,4).map(([i,j,k])=>tf(vec3(x+i*w,y+j*h,z+k*d))),shade(color,Math.min(1,f[4])),alpha)};
const human=humanoid;humanoid=function(...a){if(!noFoe)human(...a)};
sprite=function(w,type,at,color,size,turn){if(cap)cap.sprites.push({type,at,color:rgb(color),size,turn:turn||0})};
spawn=function(w,type,at,n,spread,speed){if(!cap||!type)return;const d=typeof type==='object';
 cap.spawns.push({type:d?'':type,dust:d?type.size/.07:0,color:d?rgb(type.c):0,at,n,spread,speed})};
let level=0;
hitFoe=function(f){level=Math.max(level,1);f.hurt=8};

const LISTS=[CHO,HAM,SOLO,GIN,HAI];
function record(c,s,opt={}){
 tasks=[];sprites=[];parts=[];decoys=[];tickNo=0;time=0;poseStart=0;poseId=null;shake=0;rage=!!opt.rage;paintNo=opt.paint||0;gRank=opt.rank||0;gFirst=opt.first||0;chara=c;slot=s;duo=false;
 noFoe=!!opt.noFoe;globalThis.NOHP=!!opt.noHp;
 const O=LISTS[c][s];me=player(PAINTS[paintNo%4]);me.yaw=0;
 foes=O.foes.map(([x,z])=>{const f=foe(x,z);f.yaw=yawTo(f.pos,vec3(0,0,0));return f});
 D={O,t:0,actors:[],ghosts:[],bombs:[],props:null,cmd:[],flash:0,dark:0,glitch:0};
 Tasks.run(()=>{if(D.flash>0)D.flash=Math.max(0,D.flash-.16);return true});
 const ticks=[];let lastPose=null,lastStart=null;
 cap={quads:[],sprites:[],spawns:[],draw:false};O.run.call(O);
 const len=Math.round(O.len*20);
 for(let i=0;i<len;i++){
  level=0;time=(i+1)*.05;tick();
  cap.draw=true;if(D.props)D.props();cap.draw=false;
  let pose=-1;const id=poseId??c*4+s;
  if(i===0||id!==lastPose||poseStart!==lastStart){lastPose=id;lastStart=poseStart;pose=typeof id==='number'?id:NAMES[id]}
  if(poseStart<0)pose=-1;
  // 当たりの強さ: 敵が全員打ち上げられる瞬間は大きく
  if(level&&shake>=.9)level=2;
  const streaks=(D.streaks||[]).filter(q=>q.age===0).map(q=>({a:q.a,b:q.b,col:rgb(q.col),w:q.w}));
  for(const h of(D.hits||[]))if(h.age===0)cap.sprites.push({type:'IMPACT',at:h.p,color:rgb(h.col),size:h.size*.45,turn:h.seed%6});
  for(const q of(D.debris||[]))if(q.age===0&&i%1===0)cap.spawns.push({type:'',dust:1.4,color:0x9a7a52,at:q.p.add(q.v.x*4,q.v.y*3,q.v.z*4),n:1,spread:.1,speed:0});
  // プレビューのカメラを書き出す (ゲームは画角が広いので距離は 0.62 倍)
  const look=vec3(...(D.cam||O.cam||[.2,1.3,3])),yw=D.yaw??2.6,pt=D.pitch??.28,dist=8*(D.zoom||O.zoom||1.45)*.62;
  const view=look.add(Math.sin(yw)*Math.cos(pt)*dist,Math.sin(pt)*dist,Math.cos(yw)*Math.cos(pt)*dist);
  ticks.push({view,look,me:me.pos,yaw:me.yaw,alpha:me.alpha,pose:pose??-1,dark:D.dark||0,flash:Math.max(0,D.flash||0),lines:D.lines||0,shake:Math.min(3.9,shake),glitch:D.glitch||0,hit:level,
   quads:cap.quads,sprites:cap.sprites,spawns:cap.spawns,streaks});
  shake=0;cap.quads=[];cap.sprites=[];cap.spawns=[];
  if(D.streaks)for(const q of D.streaks)if(q.age===0)q.age=.001;
 }
 cap=null;
 const n=O.foes.length,cx=O.foes.reduce((a,f)=>a+f[0],0)/n,cz=O.foes.reduce((a,f)=>a+f[1],0)/n;
 const r=Math.max(...O.foes.map(([x,z])=>Math.hypot(x-cx,z-cz)));
 return{ticks,cx,cz,r};
}
const RESULT={};
for(let c=0;c<5;c++)for(let s=0;s<4;s++){
 const n=c+'_'+s,o={noFoe:c===4&&(s===1||s===2),noHp:c===4&&s===3};
 if(c===0&&s===0)for(let v=0;v<4;v++)RESULT[n+'_v'+v]=record(c,s,{paint:v});
 else if(c===0&&s===3)for(let r=0;r<4;r++)for(let f=Math.max(0,r-1);f<=r;f++)RESULT[n+'_v'+r+f]=record(c,s,{rank:r,first:f});
 else{RESULT[n]=record(c,s,o);if(c===1&&s<3)RESULT[n+'_r']=record(c,s,{rage:true})}
}
RESULT;
