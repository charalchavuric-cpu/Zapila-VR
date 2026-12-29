# Corrige el multijugador del juego: formato oficial de PeerJS y avisos en fila.
# Uso, si se vuelve a copiar el juego desde claude.ai: python3 arreglos/multijugador.py web/index.html
import sys
p=sys.argv[1];s=open(p,encoding='utf-8',newline='').read()
if 'netPay=' in s: sys.exit('ya estaba corregido')
def r(a,b):
    global s
    assert s.count(a)==1,(s.count(a),a[:60]); s=s.replace(a,b)
r("const netMan=(type,dst,payload)=>{if(NET.ws&&NET.ws.readyState==1)NET.ws.send(JSON.stringify({type,payload,dst:netId(dst)}))};",
"""/* PeerJS cierra la conexión si el aviso no trae su formato oficial. Van en fila, primero las respuestas; si se cortó, esperan */
const netPay=(t,y)=>({...(t=='CANDIDATE'?{candidate:y.c}:{sdp:y.sdp}),type:'data',connectionId:y.sid,...(t=='OFFER'?{label:y.sid,reliable:false,serialization:'binary'}:{})});
const NCO=[];let ncoT=0;const netFila=()=>{ncoT=0;if(!NCO.length)return;if(NET.ws&&NET.ws.readyState==1)NET.ws.send(NCO.shift().d);ncoT=setTimeout(netFila,60)},netMan=(type,dst,payload)=>{const x={o:type=='OFFER'?1:0,d:JSON.stringify({type,payload:netPay(type,payload),dst:netId(dst)})},i=x.o?-1:NCO.findIndex(q=>q.o);i<0?NCO.push(x):NCO.splice(i,0,x);if(!ncoT)ncoT=setTimeout(netFila,0)};""")
r("NET.P.clear();NET.ses++;","NET.P.clear();NCO.length=0;NET.ses++;")
r("if(c.candidate&&NET.P.get(s)===p)netMan('CANDIDATE',s,{c:c.candidate,sid:p.sid})","if(c.candidate&&NET.P.get(s)===p)/* a una casilla vacía no se le mandan rutas: esperan su respuesta */p.mia&&!p.rd?(p.cs=p.cs||[]).push(c.candidate):netMan('CANDIDATE',s,{c:c.candidate,sid:p.sid})")
r("p.pc.setRemoteDescription(y.sdp).then(()=>{p.rd=1;","p.pc.setRemoteDescription(y.sdp).then(()=>{p.rd=1;(p.cs||[]).splice(0).forEach(c=>netMan('CANDIDATE',src,{c,sid:p.sid}));")
r("const y=m.payload||{};if(m.type=='OFFER')","const y=m.payload||{};y.sid=y.connectionId;y.c=y.candidate;if(m.type=='OFFER')")
r("p.sid=Math.random().toString(36).slice(2,10);","p.sid='dc_'+Math.random().toString(36).slice(2,12);")
open(p,'w',encoding='utf-8',newline='').write(s)
