(function(){
if(window.__mtBoom)return;
window.__mtBoom=1;
var L=document.createElement('div');
L.style.cssText='position:fixed;inset:0;pointer-events:none;overflow:hidden;z-index:9999';
document.body.appendChild(L);
var T=['孙平银奶奶','馒头被咬爆💥','孙平银奶奶最爱馒头','孙平银奶奶♡','咬爆馒头🥟💥'];
var last=0;
function spawn(){
var now=Date.now();
if(now-last<450)return;
last=now;
var e=document.createElement('div');
e.textContent=T[Math.floor(Math.random()*T.length)];
var sz=22+Math.random()*18;
e.style.cssText='position:absolute;left:'+(20+Math.random()*50)+'vw;top:'+(25+Math.random()*40)+'vh;font-size:'+sz+'px;font-weight:900;color:hsl('+(300+Math.random()*60)+',100%,70%);white-space:nowrap;text-shadow:0 0 10px #ff4da6,0 0 22px #ff1493;opacity:0;transform:translate(-50%,-50%) scale(.7);transition:opacity 1.2s ease,transform 2.6s cubic-bezier(.2,.7,.3,1);';
L.appendChild(e);
requestAnimationFrame(function(){
e.style.opacity='1';
e.style.transform='translate(-50%,-50%) translateY(-'+(15+Math.random()*35)+'px) scale(1)';
});
setTimeout(function(){
e.style.opacity='0';
setTimeout(function(){e.remove();},1300);
},2500);
}
if(window.PointerEvent){
document.addEventListener('pointerdown',spawn,{passive:true});
}else{
document.addEventListener('touchstart',spawn,{passive:true});
document.addEventListener('click',spawn);
}
})();
