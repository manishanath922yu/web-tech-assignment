function validateForm() {
    let name = document.getElementById("name").value;
    let email = document.getElementById("email").value;

    if (name === "" || email === "") {
        document.getElementById("message").innerText = "All fields are required!";
    } else {
        document.getElementById("message").innerText = "Form submitted successfully!";
    }
}