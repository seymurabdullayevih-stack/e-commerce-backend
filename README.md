# E-Commerce Backend API

A full-featured e-commerce backend REST API built with Spring Boot, providing authentication, product catalog management, shopping cart, orders, payments, and reviews.

## 🛠 Tech Stack

- **Java 17**
- **Spring Boot 3**
- **Spring Security** with JWT authentication
- **Spring Data JPA** / Hibernate
- **PostgreSQL**
- **Docker** & Docker Compose
- **Maven**

## ✨ Features

### Authentication
- User registration & login
- JWT access & refresh tokens
- Logout with token blacklisting

### User Management
- View & update profile
- Change password
- Delete account

### Categories
- Full CRUD
- Subcategories
- List products by category

### Products
- Full CRUD with slug generation
- Image upload/management
- Search, filtering, and pagination

### Cart
- Add, remove, and clear items
- View cart

### Addresses
- Add, update, delete, and list addresses

### Orders
- Place orders
- View order history & single order details
- Cancel orders
- Admin order management

### Payments
- Simulated payment processing

### Reviews
- Write, list, and delete product reviews

## 🚀 Getting Started

### Prerequisites
- Docker & Docker Compose
- PostgreSQL (running locally or accessible via network)
- Java 17 (for local development without Docker)

### Environment Variables

Create a `.env` file in the project root: