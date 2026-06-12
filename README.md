🛠️ Smart Fault Diagnosis System

An AI-powered industrial fault diagnosis tool that analyzes sensor data/error logs and provides diagnosis, fixes, and failure predictions.

🛠️ Tech Stack


Backend: Java 17, Spring Boot
Frontend: HTML, CSS, JavaScript
Database: MySQL 8.0
AI: Groq API (LLaMA3)
ORM: Spring Data JPA
Build: Maven


✨ Features


Root cause diagnosis from sensor data/error logs
Step-by-step fix suggestions
Predictive maintenance / failure prediction
Severity classification (Critical/High/Medium/Low)
Supports multiple machine types (CNC, Motors, HVAC, Robotic Arms, etc.)


🚀 Setup


Clone the repo
Create MySQL database: CREATE DATABASE fault_diagnosis;
Set environment variables: API_KEY (Groq), SPRING_DATASOURCE_*
Run: mvn spring-boot:run
Open: http://localhost:8085


🔗 API

POST /api/diagnose
{ "errorLog": "...", "machineType": "CNC Machine" }

GET /api/history

👩‍💻 Developer

Sneha Shankhala — B.Tech CSE, UEM Jaipur

<img width="1245" height="738" alt="image" src="https://github.com/user-attachments/assets/033cd93e-d522-4ca2-8c42-f7a05c94fd44" />
<img width="746" height="693" alt="image" src="https://github.com/user-attachments/assets/4c60e099-6b90-40aa-9e07-b84d388a4df6" />
<img width="740" height="687" alt="image" src="https://github.com/user-attachments/assets/788dcb5a-76fb-426b-ac08-e48505162718" />
