# 🎒 CampusTrack — Intelligent Lost & Found Locator

A smart campus-based Lost & Found platform where students can report
lost or found items, get auto-matched with relevant posts, and
communicate securely via live chat.

---

## 📌 Problem Statement

Losing items on campus is very common. This platform allows students
to post lost or found items, get matched automatically, and contact
each other — all within a verified campus community.

---

## ✨ Features

### 👤 Authentication & Role Management
- Login and Registration with two roles: **Student** and **Admin**
- Campus email verification
- Session-based authentication using Spring Security

### 📝 Lost & Found Posts
- Submit items with name, description, date, location and image
- Tags and categories: Electronics, Documents, Clothing, etc.

### 🔍 Smart Matching Engine
- Auto-suggests matches between lost and found items
- Fuzzy matching using **Apache Commons Text**
- Location-based filtering by campus zones or buildings

### 💬 Live Chat
- Real-time in-app messaging using **WebSocket**
- Privacy protection — personal info hidden unless shared
- Block or report inappropriate messages

### 🛡️ Admin Dashboard
- View, approve, edit, or delete posts
- Moderate flagged/reported content
- Analytics: items reported, matched, and recovered
- User engagement metrics

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Core programming language |
| Spring Boot 3.4.12 | Backend framework |
| Spring Data JPA | Database operations |
| Spring Security | Session-based authentication |
| MySQL | Database |
| WebSocket | Real-time live chat |
| Apache Commons Text | Fuzzy matching algorithm |
| Maven | Build tool |

---

## 📁 Project Structure
src/
main/
java/edu/infosys/
config/       → Security & system configuration
controller/   → REST API endpoints
model/        → Database entities (JPA)
repository/   → Database queries
service/      → Business logic
chat/         → WebSocket live chat
