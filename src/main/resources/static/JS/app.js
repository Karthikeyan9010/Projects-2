const BASE_URL = "http://localhost:8080/api";

let accountId = 1; // temporary

function register() {
    fetch(`${BASE_URL}/auth/register`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            name: document.getElementById("name").value,
            email: document.getElementById("email").value,
            password: document.getElementById("password").value
        })
    })
    .then(res => res.json())
    .then(data => {
        alert("Registered Successfully");
        window.location.href = "login.html";
    });
}

function login() {
    fetch(`${BASE_URL}/auth/login`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            email: document.getElementById("email").value,
            password: document.getElementById("password").value
        })
    })
    .then(res => res.json())
    .then(data => {
        alert("Login Success");
        window.location.href = "dashboard.html";
    });
}

function createAccount() {
    fetch(`${BASE_URL}/accounts/create/1`, { method: "POST" })
    .then(res => res.json())
    .then(data => {
        accountId = data.id;
        alert("Account Created ID: " + accountId);
    });
}

function deposit() {
    let amount = document.getElementById("depositAmount").value;

    // ✅ Validation
    if (!amount || amount <= 0) {
        alert("Enter valid amount");
        return;
    }

    fetch(`${BASE_URL}/transactions/deposit?accountId=${accountId}&amount=${amount}`, {
        method: "POST"
    })
    .then(res => {
        if (!res.ok) throw new Error("Deposit failed");
        return res.json();
    })
    .then(() => {
        alert("Deposit Successful ✅");

        // ✅ Clear input
        document.getElementById("depositAmount").value = "";

        // ✅ Reload data
        loadTransactions();
    })
    .catch(err => {
        alert(err.message);
    });
}

function withdraw() {
    let amount = document.getElementById("withdrawAmount").value;

    // ✅ Validation
    if (!amount || amount <= 0) {
        alert("Enter valid amount");
        return;
    }

    fetch(`${BASE_URL}/transactions/withdraw?accountId=${accountId}&amount=${amount}`, {
        method: "POST"
    })
    .then(res => {
        if (!res.ok) throw new Error("Withdraw failed (Check balance)");
        return res.json();
    })
    .then(() => {
        alert("Withdraw Successful ✅");

        // ✅ Clear input
        document.getElementById("withdrawAmount").value = "";

        // ✅ Reload data
        loadTransactions();
    })
    .catch(err => {
        alert(err.message);
    });
}

function loadTransactions() {
    fetch(`${BASE_URL}/transactions/${accountId}`)
    .then(res => res.json())
    .then(data => {
        let list = document.getElementById("history");
        list.innerHTML = "";

        data.forEach(tx => {
            let li = document.createElement("li");
            li.innerText = tx.type + " - ₹" + tx.amount;
            list.appendChild(li);
        });
    });
}


























