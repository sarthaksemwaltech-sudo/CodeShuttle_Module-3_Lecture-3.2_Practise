# 📚 Library Management System (Spring Boot + Hibernate + JPA Practice)

## 📖 Overview

This project is a practice assignment built while learning **Spring Boot**, **Hibernate**, and **Spring Data JPA**.

The objective of this project is to understand how Java entities are mapped to relational database tables using Hibernate and JPA annotations, along with basic SQL operations and Hibernate configuration.

This is **not a complete Library Management System**. It is a learning project focused on mastering entity mapping and database interactions.

---

## 🎯 Learning Objectives

By completing this project, I practiced:

- Creating JPA Entities
- Mapping Java classes to MySQL tables
- Configuring Hibernate
- Understanding Object Relational Mapping (ORM)
- Using JPA annotations
- Creating unique constraints
- Creating database indexes
- Automatically generating primary keys
- Managing timestamps using Hibernate
- Writing basic SQL queries

---

## 🛠 Tech Stack

- Java 21+
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

---

# 📋 Assignment Requirements

## Entity

Create an entity named:

```
Book
```

---

## Table Name

```
library_books
```

---

## Fields

| Field | Type |
|---------|------|
| id | Long |
| isbn | String |
| title | String |
| author | String |
| publisher | String |
| price | BigDecimal |
| pages | Integer |
| available | Boolean |
| createdAt | LocalDateTime |
| updatedAt | LocalDateTime |

---

## Primary Key

- Auto Increment ID
- Generated using JPA

---

## Table Configuration

Configure:

- Table name
- Unique constraint on ISBN
- Composite unique constraint on:
    - title
    - author
- Index on publisher

---

## Column Configuration

- ISBN
    - Not Null
    - Maximum length 20

- Title
    - Not Null
    - Maximum length 100

- Author
    - Not Null
    - Maximum length 50

- Publisher
    - Maximum length 40

- Price
    - Not Null

- Available
    - Default value = true

---

## Timestamp Management

Automatically maintain:

- Creation Time
- Last Updated Time

using Hibernate annotations.

---

## Hibernate Configuration

Configure:

- MySQL Database Connection
- DDL Auto
- Show SQL
- Format SQL

---

# 💻 SQL Practice

Write SQL queries to:

- Insert 5 books
- Display all books
- Find books by author
- Find books whose price is greater than ₹500
- Display available books
- Update book price using ISBN
- Delete a book using ISBN
- Count total books
- Sort books by price
- Display only title and author

---

# 📚 Concepts Practiced

- ORM (Object Relational Mapping)
- Hibernate
- JPA
- Spring Data JPA
- @Entity
- @Table
- @Id
- @GeneratedValue
- @Column
- @CreationTimestamp
- @UpdateTimestamp
- @UniqueConstraint
- @Index
- Hibernate Properties
- SQL CRUD Operations

---

# 🚀 Future Improvements

- Repository Layer
- Service Layer
- REST APIs
- Validation
- Exception Handling
- DTOs
- Pagination
- Sorting
- Relationships
    - One-to-One
    - One-to-Many
    - Many-to-One
    - Many-to-Many

---

# 📌 Project Status

✅ Practice Project (Entity Mapping & Hibernate Basics)

---

## 👨‍💻 Author

**Sarthak Semwal**

Learning Spring Boot, Hibernate, JPA, and Backend Development one project at a time.