# 📇 Smart Contact Manager

A full-stack **Smart Contact Manager** web application built using **Spring Boot, React, and MySQL** that allows users to securely manage their personal and professional contacts.

---

## 🚀 Features

* 🔐 User Authentication (JWT & OAuth - Google/GitHub)
* 👤 User Registration & Login
* 📇 Add, Update, Delete Contacts
* 🔍 Search Contacts
* 🖼️ Upload Contact Images
* 📧 Email Service Integration
* 🛡️ Secure APIs with Spring Security
* 📊 User Dashboard

---

## 🛠️ Tech Stack

### Backend

* Java
* Spring Boot
* Spring Security
* Hibernate / JPA
* Maven

### Frontend

* HTML, CSS, JavaScript
* Tailwind CSS
* React (if applicable)

### Database

* MySQL

### Other Tools

* Git & GitHub
* OAuth (Google, GitHub)

---

## 📁 Project Structure

```
src/
 ├── main/
 │   ├── java/com/scm/
 │   │   ├── config/
 │   │   ├── controllers/
 │   │   ├── entities/
 │   │   ├── repositories/
 │   │   ├── services/
 │   │   └── helpers/
 │   └── resources/
 │       ├── static/
 │       ├── templates/
 │       └── application-example.properties
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the repository

```bash
git clone https://github.com/your-username/smart-contact-manager.git
cd smart-contact-manager
```

---

### 2️⃣ Configure Environment Variables

Update your `application.properties`:

```properties
spring.security.oauth2.client.registration.google.client-id=${GOOGLE_CLIENT_ID}
spring.security.oauth2.client.registration.google.client-secret=${GOOGLE_CLIENT_SECRET}
```

---

### 3️⃣ Setup Database

* Create MySQL database
* Update DB credentials in `application.properties`

---

### 4️⃣ Install dependencies

```bash
npm install
```

---

### 5️⃣ Run the application

```bash
mvn spring-boot:run
```

---

## 🔐 Security Note

* Do NOT commit `application.properties`
* Use `.gitignore` for sensitive files
* Store secrets using environment variables

---

## 📸 Screenshots

*(Add screenshots here)*

---

## 📌 Future Enhancements

* 📱 Mobile responsive UI
* 📊 Analytics dashboard
* 🔔 Notifications
* 🌐 Deployment (AWS / Docker)

---

## 👨‍💻 Author

**Sandeep Kumar**
Full Stack Developer

---

## ⭐ Contribute

Feel free to fork this repository and contribute!

---

## 📄 License

This project is open-source and available under the MIT License.
