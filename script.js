let jobs=[
 {title:"Frontend Developer",company:"TechSoft Solutions",package:"6 LPA",location:"Hyderabad",lastDate:"Jan 15, 2027",type:"Full Time",skills:"HTML, CSS, React"},
 {title:"Python Developer",company:"DataSoft Pvt Ltd",package:"8 LPA",location:"Bangalore",lastDate:"Jan 15, 2027",type:"Full Time",skills:"Python, Django, SQL"},
 {title:"Java Developer",company:"CloudTech",package:"7 LPA",location:"Chennai",lastDate:"Jan 20, 2027",type:"Full Time",skills:"Java, Spring Boot"},
 {title:"Full Stack Developer",company:"WebWorld",package:"12 LPA",location:"Remote",lastDate:"Jan 25, 2027",type:"Remote",skills:"MERN, JavaScript"}
];
let applied=new Set();
function showJobs(list){
 let box=document.getElementById("jobList");box.innerHTML="";
 if(list.length===0){box.innerHTML="<p>No Jobs Found!</p>";return;}
 list.forEach(job=>{
  let isApplied=applied.has(job.title);
  box.innerHTML+=`<div class="job-card"><h3>${job.title}</h3><p>🏢 ${job.company}</p><p>💰 Package: ${job.package} &nbsp; 📍 ${job.location}</p><p>📅 Last Date: ${job.lastDate}</p><div class="tags"><span>${job.type}</span><span class="green">${job.package}</span></div><p style="font-size:13px">Skills: ${job.skills}</p><button class="apply-btn ${isApplied?'applied':''}" onclick="applyJob('${job.title}',this)">${isApplied?'✅ Applied':'Apply Now'}</button></div>`;
 });
}
function applyJob(title,btn){
 applied.add(title);btn.innerText="✅ Applied";btn.classList.add("applied");
 document.getElementById("applyForm").scrollIntoView({behavior:"smooth"});
 alert("✅ Applied for "+title+"! Kindha Form lo Details fill chey ra!");
}
function checkScore(){
 let name=document.getElementById("userName").value;
 let cgpa=parseFloat(document.getElementById("userCgpa").value)||0;
 let skills=document.getElementById("userSkills").value;
 let projects=parseInt(document.getElementById("userProjects").value)||0;
 let branch=document.getElementById("userBranch").value;
 if(name===""||skills===""){alert("⚠️ Please Enter Name & Skills!");return;}
 let skillCount=skills.split(",").filter(s=>s.trim()!=="").length;
 let score=Math.round(cgpa*7 + skillCount*6 + projects*4);
 if(score>98)score=98;
 let match=jobs.find(j=>j.skills.toLowerCase().includes(skills.split(",")[0].toLowerCase().trim()))||jobs[0];
 let res=document.getElementById("scoreResult");
 res.style.display="block";
 res.innerHTML=`👋 Hi ${name}! (${branch})<br>🎯 Your Smart Score: <b style="color:#9333ea;font-size:22px">${score}/100</b><br>✅ Best Match: <b>${match.title}</b> - ${match.company} (${match.package})<br>💡 Tip: Add 2 more skills to reach 90+!`;
}
function filterJobs(loc,btn){
 document.querySelectorAll(".filter-btn").forEach(b=>b.classList.remove("active"));
 btn.classList.add("active");
 if(loc==="All")showJobs(jobs);
 else showJobs(jobs.filter(j=>j.location===loc||j.type===loc));
}
function postJob(){
 let c=document.getElementById("jobCompany").value;
 let t=document.getElementById("jobTitle").value;
 let p=document.getElementById("jobPackage").value;
 let l=document.getElementById("jobLocation").value||"Remote";
 if(c===""||t===""||p===""){alert("⚠️ Please Fill Company, Title & Package!");return;}
 jobs.unshift({title:t,company:c,package:p,location:l,lastDate:"Jan 30, 2027",type:l==="Remote"?"Remote":"Full Time",skills:"General"});
 showJobs(jobs);alert("✅ Job Posted Successfully!");
 document.getElementById("jobCompany").value="";document.getElementById("jobTitle").value="";document.getElementById("jobPackage").value="";document.getElementById("jobLocation").value="";
}
function submitApplication(){
 let n=document.getElementById("applyName").value;
 let j=document.getElementById("applyJobSelect").value;
 let ph=document.getElementById("applyPhone").value;
 if(n===""||ph===""){alert("⚠️ Please Enter Name & Phone!");return;}
 document.getElementById("applyResult").innerText="✅ Thank You "+n+"! Your Application for "+j+" Submitted Successfully! We will call you on "+ph;
 alert("✅ Application Submitted Successfully!\n"+n+" - "+j);
}
document.getElementById("searchInput").addEventListener("input",function(){
 let w=this.value.toLowerCase();
 showJobs(jobs.filter(j=>j.title.toLowerCase().includes(w)||j.company.toLowerCase().includes(w)||j.skills.toLowerCase().includes(w)||j.location.toLowerCase().includes(w)));
});
document.getElementById("darkBtn").addEventListener("click",function(){
 document.body.classList.toggle("dark");
 this.innerText=document.body.classList.contains("dark")?"☀️ Light":"🌙 Dark";
});
showJobs(jobs);