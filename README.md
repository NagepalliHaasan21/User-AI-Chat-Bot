# Iron Lady AI Chat Assistant

A Spring Boot based AI-powered chat assistant designed for handling program inquiries, pricing questions, and support ticket generation for the Iron Lady platform.

---

## 🚀 Project Overview

This project is a backend-driven AI chat system that:

- Detects user intent (Pricing, Program Info, Support, etc.)
- Provides rule-based intelligent responses
- Optionally integrates OpenAI for fallback AI responses
- Stores chat history in MySQL
- Creates support tickets
- Recommends programs
- Can be accessed via Postman or Browser (HTML frontend)

---

## 🏗️ Architecture

Frontend (HTML / JS)
        ↓
REST API (Spring Boot Controller)
        ↓
ChatService
        ↓
BotEngineService
        ↓
IntentDetectionService (Rule-based + Optional AI)
        ↓
Database (MySQL)

---

## 🛠️ Tech Stack

- Java 17+
- Spring Boot 3
- Spring Data JPA
- MySQL
- Lombok
- Maven
- Optional OpenAI API
- HTML + JavaScript (Frontend)

---

## 📂 Project Structure

com.ironlady.ai_assistant
│
├── controller
│ └── ChatController.java
│
├── service
│ ├── ChatService.java
│ ├── BotEngineService.java
│ ├── IntentDetectionService.java
│ ├── RecommendationService.java
│ └── TicketService.java
│
├── entity
│ ├── ChatMessage.java
│ ├── Program.java
│ └── Ticket.java
│
├── repository
│ ├── ChatHistoryRepository.java
│ ├── ProgramRepository.java
│ └── TicketRepository.java
│
└── dto
└── ChatRequest.java


---

## 🎥 Demo Video

Watch the full working demo here:

<img width="1920" height="1080" alt="User AI Chat Bot" src="https://github.com/user-attachments/assets/5eb1adfc-83fe-46cd-8470-07e4454fbf38" />


[▶ Click here to watch the demo](https://www.loom.com/share/4009051c7e614445ab5fbc39d0108059)

---

### 📌 What This Demo Shows

- Application startup
- Database connection
- Chat API working in Postman
- Browser chat interface working
- Ticket creation for support
- Program recommendation logic

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository



git clone https://github.com/NagepalliHaasan21/User-AI-Chat-Bot.git

cd User-AI-Chat-Bot


---

### 2️⃣ Configure MySQL

Create database:



CREATE DATABASE ironladyaibot;


Update `application.properties`:



spring.datasource.url=jdbc:mysql://localhost:3306/ironladyaibot
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


---

### 3️⃣ (Optional) Add OpenAI API Key

If you want AI fallback:



ai.openai.api-key=YOUR_API_KEY


If not provided → system runs rule-based only.

---

### 4️⃣ Run Application



mvn spring-boot:run


Server starts at:



http://localhost:8080


---

## 🔗 API Endpoints

### Health Check


GET /api/chat/health


### Send Chat (POST)


POST /api/chat/test


Body:
```json
{
  "userId": 1,
  "message": "pricing"
}

Send Chat (Browser Friendly)
GET /api/chat/ask?message=pricing

🧠 Intent Types Supported

PRICING

PROGRAM_INFO

PROGRAM_RECOMMENDATION

SUPPORT

GREETING

UNKNOWN

Intent detection is primarily rule-based using keyword matching.

🗄️ Database Tables
program

| id | name | level | description |

ticket

| id | userId | description | issueType | status | createdAt |

chat_message

| id | userId | sender | message | timestamp |

🌐 Running Frontend

Open index.html (or chat.html) in browser.

It sends requests to:

http://localhost:8080/api/chat/test


Ensure:

Backend is running

CORS is enabled in ChatController

🧪 Testing with Postman

Method: POST
URL:

http://localhost:8080/api/chat/test


Body → raw → JSON

Example:

{
  "userId": 1,
  "message": "program details"
}

🎯 Current Features

✔ Rule-based Intent Detection
✔ AI fallback (optional)
✔ Chat history storage
✔ Support ticket creation
✔ Program recommendations
✔ Pricing information
✔ Browser + Postman support

🔮 Future Improvements

JWT Authentication

Role-based admin dashboard

React Frontend

Real AI contextual memory

Analytics dashboard

Production deployment

👨‍💻 Author

Nagepalli Haasan
Computer Science Engineer
