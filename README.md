# vis-interactive-design
# Visual Interactive Design — Course Experiments

A progressive series of 5 experiments from a university-level **Visual Interactive Design** course, covering the full web development stack from static HTML to Vue.js frontend and Spring Boot backend.

## 📁 Project Structure

```
vis-interactive-design/
├── docs/
│   └── 操作手册.md              # Complete lab manual (Chinese)
├── exp1-html/                   # Experiment 1: Pure HTML + inline CSS
│   └── index.html               # Personal resume page
├── exp2-css-form/               # Experiment 2: External CSS + forms
│   ├── index.html               # Resume with external stylesheet
│   ├── projects.html            # Project registration form
│   └── styles.css               # External CSS stylesheet
├── exp3-javascript/             # Experiment 3: JavaScript form validation
│   ├── projects.html            # Form with JS validation
│   ├── form-validation.js       # Client-side validation logic
│   ├── project_save.jsp         # Server-side result page (JSP)
│   └── styles.css               # Stylesheet with error states
├── exp4-5-vue/                  # Experiment 4-5: Vue.js 3 data-driven UI
│   ├── index.html               # Vue 3 powered resume (CDN)
│   └── styles.css               # Shared stylesheet
└── exp6-7-springboot/           # Experiment 6-7: Spring Boot + JPA backend
    ├── pom.xml                  # Maven project descriptor
    └── src/main/
        ├── java/com/example/studentdemo/
        │   ├── StudentDemoApplication.java
        │   ├── controller/
        │   │   ├── StudentController.java    # Basic REST endpoint
        │   │   └── ResumeController.java     # CRUD RESTful API
        │   ├── entity/
        │   │   └── Resume.java               # JPA entity
        │   ├── repository/
        │   │   └── ResumeRepository.java     # Spring Data JPA
        │   └── service/
        │       └── ResumeService.java        # Business logic layer
        └── resources/
            └── application.properties        # DB & server config
```

## 🛠️ Tech Stack

| Experiment | Technologies |
|-----------|-------------|
| 1 — HTML Basics | HTML5, inline CSS |
| 2 — CSS & Forms | HTML5, external CSS3, forms, DevTools |
| 3 — JavaScript | Vanilla JS (ES5), DOM manipulation, form validation |
| 4-5 — Vue.js | Vue 3 (CDN), reactive data, computed properties |
| 6-7 — Spring Boot | Spring Boot 2.7, Spring Data JPA, MySQL 8.0, RESTful API |

## 🚀 Quick Start

### Experiments 1–5 (Frontend)
Each experiment is a standalone static web project. Open any folder in VS Code, right-click an `.html` file → **Open with Live Server**.

### Experiment 6-7 (Full Stack)
Requires **JDK 11+**, **Maven**, and **MySQL 8.0**:

```bash
cd exp6-7-springboot
# 1. Create database
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS student_db"

# 2. Update src/main/resources/application.properties
#    Set your MySQL username and password

# 3. Run the application
mvn spring-boot:run

# 4. Test endpoints
curl http://localhost:8088/student
curl http://localhost:8088/api/resumes/init
curl http://localhost:8088/api/resumes
```

## 📝 Lab Manual

See [`docs/操作手册.md`](docs/操作手册.md) for detailed step-by-step instructions for each experiment (in Chinese).

## ⚠️ Note

All personal information in this project has been anonymized. Names, phone numbers, emails, student IDs, and other identifying details have been replaced with placeholder values for privacy.

## 📜 License

This project is for educational purposes as part of a university coursework.
