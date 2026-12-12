const version='wordclaw-ddd3a5a15868';
const assets=['index.html','manifest.webmanifest','icons/180.png','icons/192.png','icons/512.png'];
self.addEventListener('install',e=>e.waitUntil(caches.open(version).then(c=>c.addAll(assets)).then(()=>self.skipWaiting())));
self.addEventListener('activate',e=>e.waitUntil(caches.keys().then(keys=>Promise.all(keys.filter(k=>k.startsWith('wordclaw-')&&k!==version).map(k=>caches.delete(k)))).then(()=>clients.claim())));
self.addEventListener('fetch',e=>{
 if(e.request.method!=='GET')return;
 const relative=e.request.url.split('?')[0];
 const url=relative===self.registration.scope?'index.html':assets.find(x=>new URL(x,self.registration.scope).href===relative);
 if(url)e.respondWith(caches.open(version).then(c=>c.match(url)).then(hit=>hit||fetch(e.request)));
});
