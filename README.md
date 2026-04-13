# 💰 Gulak - Digital Payment Application

A full-stack **fintech payment application** inspired by Google Pay & Paytm.  
Built using **Spring Boot, MySQL, HTML, CSS, and JavaScript**.

---

## 🚀 Features

### 💳 Payments
- Send money using **UPI ID**
- Send money using **Mobile Number**
- Category-based payments (food, travel, etc.)

### 👛 Wallet System
- Wallet auto-created for every user
- Add & deduct balance
- Real-time balance updates

### 📊 Analytics
- Spending breakdown by category
- Visual charts using Chart.js

### 📜 Transaction History
- View all transactions
- Shows:
  - Sender Name
  - Receiver Name
  - Amount
  - Category

### 👥 People Section
- Quick pay to saved users
- Auto-fill UPI for fast payments

### 🎨 UI Features
- Clean dashboard UI
- Popup payment system (like real apps)
- Responsive layout

---

## 🛠️ Tech Stack

### Backend
- Java
- Spring Boot
- Spring Data JPA
- MySQL

### Frontend
- HTML
- CSS
- JavaScript
- Chart.js

---

## ⚙️ Project Structure
gulak_app/
│
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
│
└── resources/
    └── static/
        ├── dashboard.html
        └── login.html!<img width="1920" height="1020" alt="Screenshot 2026-04-13 080523" src="https://github.com/user-attachments/assets/78391018-a2e9-46ef-aba6-b46cde814508" /><img width="1920" height="1020" alt="Screenshot 2026-04-13 080353" src="https://github.com/user-attachments/assets/41c30d79-0e8a-49ca-ad9c-2d237e771b1e" />

[Uploading Screenshot 2026-04-13 080353.png…]()

---

## 🔗 API Endpoints

### 👤 User
- `POST /users/register`
- `GET /users/{id}`

### 💰 Wallet
- `GET /users/wallet/{userId}`
- `POST /users/add-money/{userId}`

### 💸 Payments
- `POST /users/send-money`
- `POST /users/send-money-upi`
- `POST /users/send-money-mobile`

### 📊 Analytics
- `GET /users/analytics/{userId}`

### 📜 Transactions
- `GET /users/transactions/{userId}`

---
## 🎯 Future Improvements

- QR Code Payment
- Bank Account Integration
- Authentication (JWT)
- Notifications System

----
## ▶️ How to Run

### 1️⃣ Clone the repository
```bash
git clone https://github.com/Devansh1404/gulak-payment-app.git


