let jobs = [
{title:"Frontend Developer", company:"TechSoft Solutions", pkg:"6 LPA", loc:"Hyderabad", type:"Full Time", date:"Jan 10, 2027", need:"HTML"},
{title:"Python Developer", company:"DataSoft Pvt Ltd", pkg:"8 LPA", loc:"Bangalore", type:"Full Time", date:"Jan 15, 2027", need:"Python"},
{title:"Java Developer", company:"CloudTech", pkg:"7 LPA", loc:"Chennai", type:"Full Time", date:"Jan 20, 2027", need:"Java"},
{title:"Full Stack Developer", company:"WebWorld", pkg:"12 LPA", loc:"Remote", type:"Remote", date:"Jan 25, 2027", need:"JavaScript"}
];
let applied = JSON.parse(localStorage.getItem('appliedJobs') || '[]');
let currentFilter = 'All';
function toggleDark(){ document.body.classList.toggle('dark'); }
function setFilter(f, btn){ currentFilter = f; document.querySelectorAll('.filter-btn').forEach(b=>b.classList.remove('active')); btn.classList.add('active'); renderJobs(); }
function searchJobs(){ renderJobs(); }
function renderJobs(){
let q = document.getElementById('searchInput').value.toLowerCase();
let list = jobs.map((j,i)=>({j,i})).filter(o=>{
let matchQ = (o.j.title+' '+o.j.company+' '+o.j.loc+' '+o.j.pkg).toLowerCase().includes(q);
let matchF = currentFilter==='All' || o.j.loc===currentFilter || o.j.type===currentFilter;
return matchQ && matchF;
});
document.getElementById('noJob').style.display = list.length===0 ? 'block' : 'none';
document.getElementById('jobList').innerHTML = list.map(o=>{
let j=o.j, i=o.i; let isDone = applied.includes(i);
return `<div class="job"><h3>${j.title}</h3><p>🏢 ${j.company}</p><p>💰 Package: ${j.pkg} | 📍 ${j.loc}</p><p>📅 Last Date: ${j.date}</p><span class="tag">${j.type}</span><span class="tag">${j.pkg}</span><br><button class="apply ${isDone?'done':''}" onclick="quickApply(${i})">${isDone?'✅ Applied':'Apply Now'}</button></div>`
}).join('');
}
function quickApply(i){ if(!applied.includes(i)){ applied.push(i); localStorage.setItem('appliedJobs', JSON.stringify(applied)); } renderJobs(); document.getElementById('apply').scrollIntoView({behavior:'smooth'}); document.getElementById('msg').innerText = "Job Selected! Fill form below & Submit!"; }
function postJob(){ let cn=document.getElementById('cName').value; let ct=document.getElementById('cTitle').value; let cp=document.getElementById('cPkg').value; let cl=document.getElementById('cLoc').value; if(!cn||!ct||!cp||!cl){ alert('Anni fill chey ra!'); return; } jobs.unshift({title:ct, company:cn, pkg:cp, loc:cl, type: cl.toLowerCase().includes('remote')?'Remote':'Full Time', date:"Jan 30, 2027", need:ct}); document.getElementById('cMsg').innerText = "🎉 Job Posted Successfully! Jobs list lo paine vachindhi!"; document.getElementById('cName').value=''; document.getElementById('cTitle').value=''; document.getElementById('cPkg').value=''; document.getElementById('cLoc').value=''; renderJobs(); document.getElementById('jobs').scrollIntoView({behavior:'smooth'}); }
function applyJob(){ let n = document.getElementById('sName').value; let b = document.getElementById('sBranch').value; if(!n || !b){ alert('Please fill Name & Branch ra!'); return; } document.getElementById('msg').innerText = "🎉 Thank You " + n + "! Your Application Submitted Successfully!"; document.getElementById('sName').value=''; document.getElementById('sBranch').value=''; document.getElementById('sPhone').value=''; }
function checkSmart(){ let name = document.getElementById('myName').value || 'Student'; let cgpa = parseFloat(document.getElementById('myCgpa').value || 0); let skills = document.getElementById('mySkills').value || ''; let proj = parseInt(document.getElementById('myProjects').value || 0); let skillCount = skills.split(',').filter(s=>s.trim()!=='').length; let score = 30; if(cgpa >= 8) score += 25; else if(cgpa >= 7) score += 18; else if(cgpa >= 6) score += 10; if(skillCount >= 5) score += 25; else if(skillCount >= 3) score += 18; else if(skillCount >= 1) score += 10; if(proj >= 5) score += 20; else if(proj >= 3) score += 14; else if(proj >= 1) score += 8; if(score > 98) score = 98; let bestJob = jobs[0]; let low = skills.toLowerCase(); if(low.includes('python')) bestJob = jobs[1]; else if(low.includes('java')) bestJob = jobs[2]; else if(low.includes('javascript') || low.includes('js')) bestJob = jobs[3]; else if(low.includes('html')) bestJob = jobs[0]; let tip = score >= 80 ? 'Excellent! Direct ga Apply chey!' : score >= 60 ? 'Good! 1-2 Skills inka add chey!' : 'Konni Projects inka chey, Score peruguthundi!'; let box = document.getElementById('smartResult'); box.style.display = 'block'; box.innerHTML = `<b>Hello ${name}! 👋</b><br><b>Your Smart Score: ${score} / 100</b><div class="score-bar"><div class="score-fill" style="width:${score}%"></div></div><b>🎯 Best Match For You:</b> ${bestJob.title} - ${bestJob.company} - ${bestJob.pkg}<br><b>💡 Smart Tip:</b> ${tip}`; box.scrollIntoView({behavior:'smooth'}); }
renderJobs();