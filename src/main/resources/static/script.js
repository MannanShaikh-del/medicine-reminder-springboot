// Login
function loginUser(e) {
  e.preventDefault();
  alert("Login Successful!");
  window.location.href = "dashboard.html";
}

// Register
function registerUser(e) {
  e.preventDefault();
  alert("Registration Successful!");
  window.location.href = "index.html";
}

// Add Medicine
function addMedicine(e) {
  e.preventDefault();
  alert("Medicine Added Successfully!");
}

// Mark Taken
function markTaken(id) {
  document.getElementById(id).innerText = "Taken";
  alert("Great! Medicine taken on time.");
}

// Mark Skipped
function markSkipped(id) {
  document.getElementById(id).innerText = "Skipped";
  alert("Warning! Dose skipped.");
}



document.addEventListener("DOMContentLoaded", function () {

  const section = document.querySelector('.mainlogo-part');

  window.addEventListener('scroll', () => {
    const position = section.getBoundingClientRect().top;
    const screenHeight = window.innerHeight;

    if(position < screenHeight - 100){
      section.classList.add('show');
    }
  });

});