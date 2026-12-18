let jobs=[
{title:"Frontend Developer",company:"TechSoft Solutions",package:"6 LPA",location:"Hyderabad",type:"Full Time",skills:"HTML, CSS, React"},
{title:"Python Developer",company:"DataSoft Pvt Ltd",package:"8 LPA",location:"Bangalore",type:"Full Time",skills:"Python, Django, SQL"},
{title:"Java Developer",company:"CloudTech",package:"7 LPA",location:"Chennai",type:"Full Time",skills:"Java, Spring Boot"},
{title:"Full Stack Developer",company:"WebWorks",package:"12 LPA",location:"Remote",type:"Remote",skills:"MERN, JavaScript"}
];
let filter="All";
function renderJobs(){
  let q=document.getElementById("search").value.toLowerCase();
  let grid=document.getElementById("jobGrid");
  let select=document.getElementById("aJob");
  grid.innerHTML=""; select.innerHTML="";
  jobs.forEach((job,i)=>{
    select.innerHTML+=`<option>${job.title} - ${job.company} - ${job.package}</option>`;
    let text=(job.title+job.company+job.location+job.skills).toLowerCase();
    if((filter==="All"||job.location===filter||job.type===filter)&&text.includes(q)){
      grid.innerHTML+=`<div class="job-card"><h3>${job.title}</h3><p>🏢 ${job.company}<br>💰 Package: ${job.package} &nbsp; 📍 ${job.location}<br>📅 Last Date: Jan 15, 2027<br>Skills: ${job.skills}</p><span class="tag">${job.type}</span><span class="tag">${job.package}</span><br><button class="apply-btn" onclick="selectJob(${i})">Apply Now</button></div>`;
    }
  });
  if(grid.innerHTML==="") grid.innerHTML="<p>No jobs found. Try another search.</p>";
}
function setFilter(f){filter=f;renderJobs();}
function selectJob(i){document.getElementById("aJob").selectedIndex=i;document.getElementById("apply").scrollIntoView({behavior:"smooth"});}
function checkScore(){
  let name=document.getElementById("sName").value||"Student";
  let cgpa=parseFloat(document.getElementById("sCgpa").value)||0;
  let skills=document.getElementById("sSkills").value.split(",").filter(s=>s.trim()).length;
  let projects=parseInt(document.getElementById("sProjects").value)||0;
  let score=Math.min(100,Math.round(cgpa*6+skills*6+projects*5));
  document.getElementById("scoreResult").innerHTML=`Hello ${name}! Your Smart Score is ${score}/100<br>`+(score>=80?"Excellent! You are ready for top companies.":score>=60?"Good! Add more skills and projects to improve.":"Keep learning. Practice skills and build more projects.");
}
function postJob(){
  let company=document.getElementById("cName").value.trim();
  let title=document.getElementById("cTitle").value.trim();
  if(!company||!title){alert("Please enter company name and job title.");return;}
  jobs.unshift({title:title,company:company,package:document.getElementById("cPackage").value||"Not Mentioned",location:document.getElementById("cLocation").value||"Remote",type:"Full Time",skills:"New Job"});
  renderJobs();alert("Job posted successfully!");
  document.getElementById("jobs").scrollIntoView({behavior:"smooth"});
}
function applyJob(){
  let name=document.getElementById("aName").value.trim();
  if(!name){alert("Please enter your full name.");return;}
  document.getElementById("applyResult").innerText="Application submitted successfully. All the best, "+name+"!";
}
function toggleDark(){
  document.body.classList.toggle("dark");
  document.getElementById("darkBtn").innerText=document.body.classList.contains("dark")?"☀️ Light":"🌙 Dark";
}
renderJobs();
