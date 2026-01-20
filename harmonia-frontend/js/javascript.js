
document.addEventListener("DOMContentLoaded", () => {
    const filterButtons = document.querySelectorAll(".filter-btn");
    const recipeCards = document.querySelectorAll(".recipe-card");

    filterButtons.forEach(button => {
        button.addEventListener("click", () => {
            const filter = button.getAttribute("data-filter");
            filterButtons.forEach(btn => btn.classList.remove("active"));
            button.classList.add("active");
            recipeCards.forEach(card => {
                if (filter === "all" || card.classList.contains(filter)) {
                    card.style.display = "block";
                } else {
                    card.style.display = "none";
                }
            });
        });
    });
});
function calculateStress() {
    const quizForm = document.getElementById("stress-quiz");
    let totalScore = 0;
    quizForm.querySelectorAll("select").forEach(select => {
        totalScore += parseInt(select.value);
    });
    const resultDiv = document.getElementById("result");
    resultDiv.classList.remove("d-none");

    if (totalScore <= 4) {
        resultDiv.className = "alert alert-success";
        resultDiv.textContent = "Votre niveau de stress est faible. Continuez à prendre soin de vous !";
    } else if (totalScore <= 6) {
        resultDiv.className = "alert alert-warning";
        resultDiv.textContent = "Votre niveau de stress est modéré. Pensez à vous accorder des pauses !";
    } else {
        resultDiv.className = "alert alert-danger";
        resultDiv.textContent = "Votre niveau de stress est élevé. Essayez des techniques de relaxation.";
    }
}
document.addEventListener("DOMContentLoaded", () => {
    const signupForm = document.getElementById("inscription-form");

    if (signupForm) {
        signupForm.addEventListener("submit", (e) => {
            e.preventDefault();

            const password = document.getElementById("password").value;
            const email = document.getElementById("email").value;

            if (password.length < 6) {
                alert("Le mot de passe doit contenir au moins 6 caractères !");
            } else if (!email.includes("@")) {
                alert("Veuillez entrer un email valide !");
            } else {
                alert("Inscription réussie !");
                signupForm.reset();
            }
        });
    }
});
