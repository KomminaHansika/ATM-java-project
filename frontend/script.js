let correctPin = 2705;
let balance = 100000;
let attempts = 0;

function login() {
    let pin = document.getElementById("pin").value;

    if (pin == correctPin) {
        document.getElementById("menu").style.display = "block";
        document.getElementById("msg").innerText = "Login successful";
    } else {
        attempts++;
        document.getElementById("msg").innerText = "Wrong PIN";

        if (attempts === 3) {
            document.getElementById("msg").innerText = "Card blocked!";
        }
    }
}

function withdraw() {
    let amt = Number(document.getElementById("amount").value);

    if (amt > 0 && amt % 100 === 0 && amt <= balance) {
        balance -= amt;
        updateBalance();
        show("Withdrawal successful");
    } else {
        show("Invalid withdrawal");
    }
}

function deposit() {
    let amt = Number(document.getElementById("amount").value);

    if (amt > 0) {
        balance += amt;
        updateBalance();
        show("Deposit successful");
    } else {
        show("Invalid amount");
    }
}

function payment() {
    let amt = Number(document.getElementById("amount").value);

    if (amt > 0 && amt <= balance) {
        balance -= amt;
        updateBalance();
        show("Payment successful");
    } else {
        show("Insufficient funds");
    }
}

function updateBalance() {
    document.getElementById("balance").innerText = balance;
}

function show(msg) {
    document.getElementById("msg").innerText = msg;
}
