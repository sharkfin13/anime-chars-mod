// プレビューの振り付けをそのまま実行して、MOD が再生する形に書き出す
'use strict';
const fs=require('fs'),path=require('path'),vm=require('vm'),zlib=require('zlib');
const here=__dirname,out=path.join(here,'../../src/main/resources/hirechars/shows');
const moves=JSON.parse(fs.readFileSync(process.argv[2],'utf8'));
const read=f=>fs.readFileSync(path.join(here,f),'utf8');
const code=['const MOVES='+JSON.stringify(moves.moves)+';const SPRITES={};const DURATION=[];',
 "const nothing=new Proxy(function(){},{get:(t,k)=>k===Symbol.toPrimitive?()=>0:nothing,apply:()=>nothing,set:()=>true});",
 "const document={getElementById:()=>({getContext:()=>nothing,width:854,height:480,addEventListener(){}})};",
 "class Image{};",
 read('engine.js'),read('helpers.js'),read('hire.js'),read('gin.js'),read('cho.js'),read('ham.js'),read('hai.js'),read('capture.js')].join('\n;\n');
const results=vm.runInNewContext(code,{console,Math:Object.create(Math,{random:{value:(()=>{let s=1;return()=>(s=(s*48271)%2147483647)/2147483647})()}}),NAMES:moves.names});

const NM=moves.names;
const SPRITE=['INK','DROP','DAB','CURSOR','WINDOW','GEAR','GEAR_FLAT','BIT','CLEAR','GLOW','SPARK','AURA','RING','SLASH','IMPACT','METEOR','BOX'];
const VANILLA=['FLAME','LARGE_SMOKE','SMOKE','POOF','EXPLOSION_EMITTER','CRIT','ELECTRIC_SPARK','FIREWORK','CLOUD','END_ROD','HAPPY_VILLAGER','SWEEP_ATTACK','FLASH','TOTEM_OF_UNDYING','ENCHANT','ITEM_SLIME','WITCH','SQUID_INK','SNOWFLAKE','ANGRY_VILLAGER'];
class W{constructor(){this.b=[]}u8(v){this.b.push(Math.max(0,Math.min(255,Math.round(v)))&255)}u16(v){v=Math.max(0,Math.min(65535,Math.round(v)));this.b.push(v>>8,v&255)}
 i16(v){v=Math.max(-32768,Math.min(32767,Math.round(v)))&65535;this.b.push(v>>8,v&255)}pos(p){this.i16(p.x*64);this.i16(p.y*64);this.i16(p.z*64)}rgb(c){this.u8(c>>16);this.u8((c>>8)&255);this.u8(c&255)}}
fs.mkdirSync(out,{recursive:true});
let total=0;
fs.rmSync(out,{recursive:true,force:true});fs.mkdirSync(out,{recursive:true});
for(const[name,{ticks,cx,cz,r}]of Object.entries(results)){
 const w=new W();w.u16(ticks.length);w.i16(cx*64);w.i16(cz*64);w.i16(r*64);
 if(process.env.POSE)console.log(name,ticks.length,"last-hit",ticks.reduce((a,t,i)=>t.hit?i:a,-1),ticks.flatMap((t,i)=>t.pose>=0?[i+":"+(t.pose<28?t.pose:Object.keys(NM).find(k=>NM[k]===t.pose))]:[]).join(" "));
 if(process.env.INFO){const h=ticks.flatMap((t,i)=>t.hit?[i+':'+t.hit]:[]),m=ticks.map(t=>t.me);console.log(name,ticks.length,'cz',cz.toFixed(1),'r',r.toFixed(1),'hits',h.join(' '),'x',Math.min(...m.map(p=>p.x)).toFixed(1),Math.max(...m.map(p=>p.x)).toFixed(1),'y',Math.max(...m.map(p=>p.y)).toFixed(1),'z',Math.min(...m.map(p=>p.z)).toFixed(1),Math.max(...m.map(p=>p.z)).toFixed(1),'end',m.at(-1).x.toFixed(1),m.at(-1).z.toFixed(1),'q',Math.max(...ticks.map(t=>t.quads.length)))}
 for(const t of ticks){
  w.pos(t.me);w.i16(t.yaw);w.u8(t.alpha*255);w.i16(t.pose);w.u8(t.dark*255);w.u8(t.flash*255);w.u8(t.lines*255);w.u8(t.shake*64);w.u8(t.glitch*255);w.u8(t.hit);w.pos(t.view);w.pos(t.look);
  w.u16(t.quads.length);for(const q of t.quads){w.rgb(q.c);w.u8(q.a*255);for(const p of q.p)w.pos(p)}
  w.u16(t.sprites.length);for(const s of t.sprites){w.u8(SPRITE.indexOf(s.type));w.pos(s.at);w.rgb(s.color);w.u16(s.size*256);w.i16(s.turn*256)}
  w.u16(t.spawns.length);for(const s of t.spawns){w.u8(s.dust?255:Math.max(0,VANILLA.indexOf(s.type)));w.rgb(s.color);w.u8(s.dust*32);w.pos(s.at);w.u8(s.n);w.u8(s.spread*64);w.u8(s.speed*64)}
  w.u16(t.streaks.length);for(const s of t.streaks){w.pos(s.a);w.pos(s.b);w.rgb(s.col);w.u8(s.w)}
 }
 const data=zlib.gzipSync(Buffer.from(w.b),{level:9});total+=data.length;
 fs.writeFileSync(path.join(out,name+'.bin'),data);
}
console.log('shows',Object.keys(results).length,'bytes',total);
