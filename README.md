# 📦 Zwigato – Food Delivery Backend (Spring Boot)

A backend-only food delivery application inspired by Zomato/Swiggy.  
This project was built while learning **Spring Boot**, focusing on real-world backend concepts such as JPA relationships, layered architecture, entity mapping, and MySQL integration.

---

## 🚀 Tech Stack

| Technology | Purpose |
|-----------|---------|
| ☕ Java | Main language |
| 🌱 Spring Boot | Backend framework |
| 🗄️ Spring Data JPA | ORM & database operations |
| 🐬 MySQL | Database |
| 🧰 Lombok | Reduce boilerplate code |
| 📦 Maven | Dependency management |

---

## 🎯 Project Overview

Zwigato Backend provides APIs for:

- Customer management  
- Restaurant & menu item management  
- Order creation  
- Order item handling  
- Payment processing  
- Assigning delivery partners  
- Tracking order status  

This project has **no frontend**. All APIs are tested using **Postman**.

---

## 🧱 Models / Entities

### 👤 Customer
- id, name, mobile, gender  
- One-to-Many Addresses  
- One-to-Many Orders  

### 📍 Address
- houseNo, city, pincode  
- Unidirectional mapping from Customer  

### 🍽️ Restaurant
- id, name, location, open/closed  
- Menu items list (depending on mapping type)

### 🍲 MenuItems
- dish name, price, veg/non-veg, category  
- Linked with restaurants  

### 🛒 OrderEntity
- totalCost, createdAt, orderStatus  
- Belongs to one Customer  
- Has many OrderItems  
- Has one Payment  
- Assigned to one DeliveryPartner  

### 🧾 OrderItems
- quantity, price  
- Linked with MenuItems & OrderEntity  

### 💳 Payment
- price, method, status, timestamp  
- One-to-One with OrderEntity  

### 🚚 DeliveryPartner
- id, name, phone, availability  
- One delivery partner → many orders  

---


---

## 🛠️ Features Implemented

### ✔ Customer APIs
- Add customer  
- Add address  
- Fetch customer details  

### ✔ Restaurant APIs
- Add restaurants  
- Add menu items  
- Fetch menus by restaurant  

### ✔ Order APIs
- Create an order  
- Add items to order  
- Update order status  

### ✔ Payment APIs
- Create payment for an order  
- Update payment status  

### ✔ Delivery Partner APIs
- Add delivery partners  
- Assign partner to order  
- Update partner availability  

---

🏗️ Future Enhancements

JWT Authentication

Role-based Access (Admin, Customer, Delivery Partner)

Cart System

Coupon & Offers

Notification service

Docker Deployment

Restaurant analytics


---
---

## ⭐ Author

### 👤 **Prakhar Sonker**

![Java](https://img.shields.io/badge/Java-17+-red?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Backend-green?style=for-the-badge&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?style=for-the-badge&logo=mysql)
![Backend Developer](https://img.shields.io/badge/Backend%20Developer-Java%20%7C%20Spring%20Boot-orange?style=for-the-badge)

💻 **Backend Developer (Java & Spring Boot)**  
🚀 Passionate about building real backend systems  
📚 Learning through hands-on development  
🌱 Growing in **DSA, Spring Framework & System Design**

---

### 🔗 Connect With Me

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Prakhar%20Sonker-blue?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/prakhar-sonker)
[![GitHub](https://img.shields.io/badge/GitHub-prakhar--Sonker-black?style=for-the-badge&logo=github)](https://github.com/prakhar-Sonker)

---

⭐ *If you like this project, please star the repository — it motivates me to build more!*




