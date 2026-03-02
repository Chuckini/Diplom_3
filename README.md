Stellar Burgers — UI Automation Tests
---
## 🚀 Tech Stack  

<p align="center">
<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=28&duration=2500&pause=800&color=00C2FF&center=true&vCenter=true&width=950&lines=Java+11%2B;JUnit+4+UI+Testing;Selenium+WebDriver;Allure+Reporting;Page+Object+Model;Chrome+%26+Yandex+Browser" />
</p>

<p align="center">
<table>
<tr>

<td align="center" width="130">
<img src="https://skillicons.dev/icons?i=java" width="60"/><br>
<b>Java</b><br>11+
</td>

<td align="center" width="130">
<img src="https://skillicons.dev/icons?i=maven" width="60"/><br>
<b>Maven</b><br>3.8+
</td>

<td align="center" width="130">
<img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/junit/junit-original.svg" width="60"/><br>
<b>JUnit</b><br>4
</td>

<td align="center" width="130">
<img src="https://raw.githubusercontent.com/SeleniumHQ/selenium/trunk/common/src/web/favicon.ico" width="60"/><br>
<b>Selenium</b><br>WebDriver
</td>

<td align="center" width="130">
<img src="https://raw.githubusercontent.com/allure-framework/allure2/master/.github/images/allure-logo.svg" width="60"/><br>
<b>Allure</b><br>Report
</td>

<td align="center" width="130">
<img src="https://skillicons.dev/icons?i=idea" width="60"/><br>
<b>IntelliJ IDEA</b><br>2023+
</td>

</tr>
</table>


---

##  Project Description

UI automation testing project for **Stellar Burgers** web application.

✅ Page Object Model (POM) for maintainable tests  
✅ Cross-browser run: **Google Chrome** and **Yandex Browser**  
✅ Allure report with test steps and artifacts  

---


## 📁 Project Structure 

```text
Diplom_3
│
├── .idea/
├── .mvn/
├── allure-results/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── pageobject/
│   │           ├── ForgotPasswordPage.java
│   │           ├── HomePageBurgers.java
│   │           ├── LoginPageBurgers.java
│   │           └── SignUpPageBurgers.java
│   │
│   └── test/
│       └── java/
│           ├── api/
│           │   └── UserApi.java
│           │
│           ├── constants/
│           │   ├── Urls.java
│           │   └── ValidationMessages.java
│           │
│           ├── testdata/
│           │   ├── TestUser.java
│           │   └── TestUserFactory.java
│           │
│           ├── AuthorizedBaseTest.java
│           ├── BaseTest.java
│           ├── ConstructorNavigationTest.java
│           ├── LoginTest.java
│           └── RegistrationTest.java
│
├── target/
├── .gitignore
└── pom.xml
```

##  Task 3. UI Autotests — Covered Scenarios

### 📝 Registration
- successful registration
- error for invalid password (minimum password length is **6 characters**)

### 🔐 Login
- login via **"Sign in to account"** button on the main page
- login via **"Personal Account"** button
- login via button from the registration form
- login via button from the password recovery form

###  Constructor Section
Verify navigation between constructor tabs:
- **Buns**
- **Sauces**
- **Fillings**

---

##  Page Object Model

All UI elements used in tests are described via **Page Object** classes:
- locators are stored in Page Objects
- actions are wrapped in methods (click, type, wait)
- tests contain only business steps and assertions

---

## ⚙️ Setup

### Requirements
- **Java 11+**
- **Maven 3.8+**
- **Google Chrome** installed
- **Yandex Browser** installed
- (Optional) **Allure CLI**

### Check versions
```bash
java -version
mvn -version
````

### Install Allure CLI (optional)

#### macOS (Homebrew)

```bash
brew install allure
allure --version
```

#### Windows (Scoop)

```bash
scoop install allure
allure --version
```

---

##  Environment Configuration

### Option A — via JVM parameter (recommended)

```bash
mvn clean test -DbaseUrl=https://stellarburgers.example.com
```

### Option B — via environment variable

#### macOS / Linux

```bash
export BASE_URL=https://stellarburgers.example.com
mvn clean test
```

#### Windows (PowerShell)

```powershell
$env:BASE_URL="https://stellarburgers.example.com"
mvn clean test
```

### Default

If nothing is provided, the tests use the default URL from `constants/Urls.java`.

---

##  Run Tests in Different Browsers

### Chrome

```bash
mvn clean test -Dbrowser=chrome
```

### Yandex Browser

```bash
mvn clean test -Dbrowser=yandex
```

> Browser selection must be supported in your driver factory / base test logic.

---

## ▶️ Run Tests

```bash
mvn clean test
```

---

## 📊 Allure Report

Generate report:

```bash
mvn allure:report
```

Open report:

```bash
mvn allure:serve
```

If needed:

```bash
allure serve target/allure-results
```

---

## 📌 Result

✅ Project pushed to GitHub
✅ Tests run in **Chrome** and **Yandex Browser**
✅ Allure report generated

---

## 👩‍💻 Author
Anna Korolchuk

QA Automation Educational Project — Praktikum

