# 🚀 ServiceNow Job Portal Website

A full-stack Job Portal Web Application built using Spring Framework (Spring 4) and Thymeleaf, where job seekers can search and apply for jobs, and recruiters can post and manage job listings.

---

## 📌 Project Overview

This platform connects job seekers with recruiters through a structured hiring system. It provides profile management, job search with filters, application tracking, and recruiter dashboards.

---

## 🛠 Tech Stack

Backend: Spring Framework 4 (Spring MVC, Spring Data JPA, Spring Security)  
Frontend: Thymeleaf, HTML5, CSS3, Bootstrap  
Database: MySQL  
ORM: Hibernate  
Build Tool: Maven  
Server: Apache Tomcat  
Authentication: Spring Security  

---

## 👤 User Roles

### 👨‍💼 Job Seeker
- Create and edit profile  
- Upload profile photo & resume  
- Search jobs by title, location, employment type, work mode, and date posted  
- Apply for jobs  
- Save jobs for later  
- View application status  

### 🧑‍💼 Recruiter
- Create recruiter profile  
- Post new jobs  
- Edit job postings  
- View applicants  
- Track number of candidates applied  

---

## ✨ Key Features

### 🔍 Smart Job Search
- Keyword-based search  
- Location filtering  
- Employment type filter (Full-time, Part-time, Freelance)  
- Work mode filter (Remote, Office, Hybrid)  
- Date filters (Today, Last 7 Days, Last 30 Days)  

### 📄 Resume & Profile Management
- Profile image upload  
- Resume upload (PDF)  
- Skills management with experience levels  

### 💾 Job Actions
- Apply to jobs  
- Save jobs  
- Track applied/saved status in dashboard  

### 🔐 Secure Authentication
- Role-based access (Job Seeker / Recruiter)  
- Login & logout using Spring Security  

---

## 🗂 Project Structure

src/main/java/com/learn/jobprofile

controller → Spring MVC Controllers  
entity → JPA Entity Classes  
repository → JPA Repositories  
services → Business Logic Layer  
util → File Upload Utility  
config → Security & MVC Config  

---

## ⚙️ How to Run

### 1️⃣ Clone the Repository
git clone https://github.com/yourusername/job-portal.git  
cd job-portal  

### 2️⃣ Configure Database

Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/jobportal  
spring.datasource.username=root  
spring.datasource.password=yourpassword  
spring.jpa.hibernate.ddl-auto=update  

### 3️⃣ Run Application

mvn spring-boot:run  

Open in browser:  
http://localhost:8080/dashboard/

---

## 📁 File Uploads

Uploaded files are stored locally in:

/photos/candidate/{userId}/

---

## 🧠 Learning Outcomes

- Implemented MVC architecture  
- Used Hibernate ORM with JPA relationships  
- Built dynamic filtering system  
- Managed file uploads securely  
- Applied role-based security  
- Handled real-world issues like multipart limits, detached entity updates, and optimistic locking  

---

## 📌 Future Improvements

- Pagination for job results  
- Email notifications  
- REST API version  
- Admin dashboard  
- Cloud storage for resumes  

---

## 👨‍💻 Author

Tanay Chakraborty  
Full Stack Java Developer
