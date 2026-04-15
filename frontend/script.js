const API_BASE_URL = 'http://localhost:8080';

// Utility function to display messages
function showMessage(elementId, msg, isError = false) {
    const el = document.getElementById(elementId);
    el.textContent = msg;
    el.className = 'message ' + (isError ? 'error-text' : 'success-text');
    setTimeout(() => { el.textContent = ''; }, 5000);
}

// 1. Create Account
document.getElementById('createAccountForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const name = document.getElementById('custName').value;
    const email = document.getElementById('custEmail').value;
    const balance = document.getElementById('initBalance').value;

    try {
        const response = await fetch(`${API_BASE_URL}/accounts/create`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ name, email, balance })
        });
        
        if (response.ok) {
            const data = await response.json();
            showMessage('createMsg', `Account created successfully! Account No: ${data.accountNumber}`);
            document.getElementById('createAccountForm').reset();
            loadAllAccounts(); // refresh list
        } else {
            showMessage('createMsg', 'Failed to create account.', true);
        }
    } catch (error) {
        showMessage('createMsg', 'Error connecting to server.', true);
        console.error(error);
    }
});

// 2. Check Account Status
document.getElementById('checkAccountForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const accNo = document.getElementById('searchAccNo').value;

    try {
        const response = await fetch(`${API_BASE_URL}/accounts/${accNo}`);
        
        if (response.ok) {
            const data = await response.json();
            document.getElementById('detailName').textContent = data.name;
            document.getElementById('detailEmail').textContent = data.email;
            document.getElementById('detailBalance').textContent = data.balance;
            document.getElementById('accountDetails').style.display = 'block';
            showMessage('checkMsg', 'Account found.');
        } else {
            document.getElementById('accountDetails').style.display = 'none';
            showMessage('checkMsg', 'Account not found.', true);
        }
    } catch (error) {
        showMessage('checkMsg', 'Error connecting to server.', true);
        console.error(error);
    }
});

// 3. Tab Switching for Transactions
function switchTab(tabId, event) {
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.style.display = 'none';
        tab.classList.remove('active');
    });
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.classList.remove('active');
    });

    document.getElementById(tabId).style.display = 'flex';
    document.getElementById(tabId).classList.add('active');
    event.currentTarget.classList.add('active');
}

// Deposit
document.getElementById('depositTab').addEventListener('submit', async (e) => {
    e.preventDefault();
    const accNo = document.getElementById('depAccNo').value;
    const amount = document.getElementById('depAmount').value;

    try {
        const response = await fetch(`${API_BASE_URL}/transactions/deposit`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ accNo, amount })
        });
        const msg = await response.text();
        showMessage('txMsg', msg, !response.ok);
        if(response.ok) document.getElementById('depositTab').reset();
    } catch (error) {
        showMessage('txMsg', 'Error making deposit.', true);
    }
});

// Withdraw
document.getElementById('withdrawTab').addEventListener('submit', async (e) => {
    e.preventDefault();
    const accNo = document.getElementById('withAccNo').value;
    const amount = document.getElementById('withAmount').value;

    try {
        const response = await fetch(`${API_BASE_URL}/transactions/withdraw`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ accNo, amount })
        });
        const msg = await response.text();
        showMessage('txMsg', msg, !response.ok);
        if(response.ok) document.getElementById('withdrawTab').reset();
    } catch (error) {
        showMessage('txMsg', 'Error making withdraw.', true);
    }
});

// Transfer
document.getElementById('transferTab').addEventListener('submit', async (e) => {
    e.preventDefault();
    const fromAcc = document.getElementById('transFrom').value;
    const toAcc = document.getElementById('transTo').value;
    const amount = document.getElementById('transAmount').value;

    try {
        const response = await fetch(`${API_BASE_URL}/transactions/transfer`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ fromAcc, toAcc, amount })
        });
        const msg = await response.text();
        showMessage('txMsg', msg, !response.ok);
        if(response.ok) document.getElementById('transferTab').reset();
    } catch (error) {
        showMessage('txMsg', 'Error making transfer.', true);
    }
});

// 4. Load All Accounts
async function loadAllAccounts() {
    try {
        const response = await fetch(`${API_BASE_URL}/accounts/all`);
        if (response.ok) {
            const accounts = await response.json();
            const tbody = document.querySelector('#accountsTable tbody');
            tbody.innerHTML = '';
            
            accounts.forEach(acc => {
                const tr = document.createElement('tr');
                tr.innerHTML = `
                    <td>${acc.accountNumber}</td>
                    <td>${acc.name}</td>
                    <td>${acc.email}</td>
                    <td>$${acc.balance}</td>
                `;
                tbody.appendChild(tr);
            });
        }
    } catch (error) {
        console.error("Could not load accounts", error);
    }
}

document.getElementById('loadAccountsBtn').addEventListener('click', loadAllAccounts);

// Call on startup
loadAllAccounts();

// 5. Chat Assistant
const chatLog = document.getElementById('chatLog');

function appendMessage(msg, isUser = false) {
    const p = document.createElement('p');
    p.textContent = msg;
    p.className = isUser ? 'user-message' : 'bot-message';
    chatLog.appendChild(p);
    chatLog.scrollTop = chatLog.scrollHeight;
}

document.getElementById('chatForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const inputField = document.getElementById('chatMessage');
    const message = inputField.value;
    
    if(!message.trim()) return;

    appendMessage(message, true);
    inputField.value = '';

    try {
        const response = await fetch(`${API_BASE_URL}/chat`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ message })
        });
        
        if (response.ok) {
            const data = await response.json();
            appendMessage(data.reply);
        } else {
            appendMessage('Connection error with the assistant.');
        }
    } catch (error) {
        appendMessage('Error: Could not reach the server.');
    }
});

document.getElementById('resetChatBtn').addEventListener('click', async () => {
    try {
        await fetch(`${API_BASE_URL}/chat/reset`, { method: 'POST' });
        chatLog.innerHTML = '<p class="bot-message">Conversation reset. How can I help you?</p>';
    } catch (error) {
        console.error('Error resetting chat', error);
    }
});
