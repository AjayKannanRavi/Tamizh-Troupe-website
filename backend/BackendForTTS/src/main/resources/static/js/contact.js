async function submitContact(e){
  e.preventDefault();
  const status=document.getElementById('status');
  status.innerText='Sending...';
  const payload={
    name:document.getElementById('name').value,
    email:document.getElementById('email').value,
    message:document.getElementById('message').value
  };
  try{
    const res=await fetch('http://localhost:8080/api/contacts',{
      method:'POST',
      headers:{'Content-Type':'application/json'},
      body:JSON.stringify(payload)
    });
    if(res.ok){
      status.innerText='Message sent successfully!';
      document.getElementById('contactForm').reset();
    }else{
      status.innerText='Failed to send. Try again.';
    }
  }catch(err){
    status.innerText='Error connecting to server.';
  }
}
