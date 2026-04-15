# Simple Banking Application

A basic Web-based Banking Application built with a Java Backend and a simple HTML/CSS/JS Frontend.

## Project Structure
```
banking-application/
├── backend/       (Java APIs using Spark and Gson)
├── frontend/      (HTML, CSS, Vanilla JS)
├── README.md      (Project Documentation)
└── LICENSE        (MIT License)
```

## Features
- Create Bank Accounts
- Check Account Details and Balances
- Perform Transactions (Deposit, Withdraw, Transfer)
- List All Accounts in the system
- Simple Banking Assistant Web Chatbot

## Setup and Running

### 1. Backend Server
1. Navigate to the `backend` folder.
2. The backend is a Java maven project. You can run it from your IDE by executing the `main` method in `ApiServer.java` (located at `com.bank.ApiServer`).
3. The server will start on `http://localhost:8080`.
4. CORS is enabled, so the frontend can communicate with it easily.

### 2. Frontend App
1. Open the `frontend` folder.
2. Double-click on `index.html` to open it in your browser, or host it using a simple live server (e.g., VSCode Live Server extension).
3. The frontend is set up to communicate directly to the API endpoints running on `localhost:8080`.

## Assumptions
- Code logic uses simple memory/file stores as originally structured.
- Frontend directly uses the specific JSON structures provided by the backend for ease of learning and usage.

## License
Provided under the MIT License - see the LICENSE file for details.
