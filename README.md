# Spring Boot Basic - Tag 4: Thymeleaf Forms & MVC-Pattern

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)
![Java](https://img.shields.io/badge/Java-17-orange)
![Maven](https://img.shields.io/badge/Maven-3.9-blue)
![Status](https://img.shields.io/badge/Status-Production%20Ready-success)

> **Von Elyndra Valen, Senior Entwicklerin bei Java Fleet Systems Consulting**

## 📋 Inhaltsverzeichnis

- [Überblick](#überblick)
- [Features](#features)
- [Technologie-Stack](#technologie-stack)
- [Projektstruktur](#projektstruktur)
- [Installation & Start](#installation--start)
- [Verwendung](#verwendung)
- [Validation](#validation)
- [Error-Handling](#error-handling)
- [Endpunkte](#endpunkte)
- [Best Practices](#best-practices)
- [Troubleshooting](#troubleshooting)

---

## 🎯 Überblick

Dieses Projekt demonstriert **Production-Ready Thymeleaf Forms** mit dem kompletten **MVC-Pattern** in Spring Boot. Es ist das praktische Begleitprojekt zu **Tag 4** der Spring Boot Basic Kursreihe.

### Was du lernst

- ✅ HTML-Formulare mit Thymeleaf erstellen (`th:object`, `th:field`, `th:action`)
- ✅ Vollständiges CRUD (Create, Read, Update, Delete)
- ✅ Production-Ready Validation (Standard + Custom Validators)
- ✅ Professional Error-Handling (Custom 404/500 Pages)
- ✅ Whitespace-Trimming mit `@InitBinder`
- ✅ MVC-Pattern komplett verstehen
- ✅ Service-Wiederverwendung (ein Service für REST API + HTML Interface)

---

## ⚡ Features

### CRUD Operations
- **CREATE**: Neue Person mit Validation
- **READ**: Liste aller Personen + Detail-Ansicht
- **UPDATE**: Person bearbeiten mit Pre-Filled Form
- **DELETE**: Person löschen mit Bestätigungs-Dialog

### Production-Ready Validation
- **Standard Validators**: `@NotBlank`, `@Size`, `@Email`, `@Pattern`
- **Custom Validator**: `@ValidGermanPhone` für deutsche Telefonnummern
- **Error Messages**: Schöne Fehleranzeige im Template
- **Whitespace-Trimming**: Automatisch mit `@InitBinder`

### Professional Error-Handling
- **404 Page**: Custom "Seite nicht gefunden"
- **500 Page**: Custom "Server-Fehler"
- **Generic Error Page**: Fallback für andere Fehler

### User Experience
- Responsive Design
- Moderne Farbgebung (Gradient Background)
- Hover-Effekte auf Buttons
- Bestätigungs-Dialog beim Löschen
- Klare Fehler-Messages
- Mobile-friendly

---

## 🛠 Technologie-Stack

| Technologie | Version | Verwendung |
|-------------|---------|------------|
| **Java** | 17 | Programmiersprache |
| **Spring Boot** | 3.2.0 | Framework |
| **Thymeleaf** | 3.2.0 | Template Engine |
| **Jakarta Validation** | 3.0.2 | Bean Validation |
| **Lombok** | 1.18.30 | Boilerplate-Reduktion |
| **Maven** | 3.9+ | Build-Tool |

---

## 📁 Projektstruktur

```
Tag-4-spring-boot-Spring-Web-MVC-master/
├── src/
│   ├── main/
│   │   ├── java/com/example/helloworldapi/
│   │   │   ├── HelloWorldApiApplication.java     # Main Application
│   │   │   ├── controller/
│   │   │   │   ├── PersonViewController.java     # HTML-Controller
│   │   │   │   └── CustomErrorController.java    # Error-Handling
│   │   │   ├── model/
│   │   │   │   └── Person.java                   # Entity mit Validation
│   │   │   ├── service/
│   │   │   │   └── PersonService.java            # Business-Logik
│   │   │   └── validation/
│   │   │       ├── ValidGermanPhone.java         # Custom Annotation
│   │   │       └── GermanPhoneValidator.java     # Validator-Implementierung
│   │   └── resources/
│   │       ├── application.properties            # Konfiguration
│   │       ├── static/
│   │       │   └── css/
│   │       │       └── style.css                 # Komplettes Styling
│   │       └── templates/
│   │           ├── persons-list.html             # Liste
│   │           ├── person-details.html           # Details
│   │           ├── person-form.html              # Create-Form
│   │           ├── person-edit-form.html         # Edit-Form
│   │           └── error/
│   │               ├── 404.html                  # Not Found
│   │               ├── 500.html                  # Server Error
│   │               └── generic.html              # Generic Error
├── pom.xml
└── README.md
```

---

## 🚀 Installation & Start

### Voraussetzungen

- Java 17 oder höher
- Maven 3.9 oder höher
- IDE deiner Wahl (NetBeans, IntelliJ IDEA, Eclipse, VS Code)

### Schritt 1: Projekt klonen/entpacken

```bash
# Falls ZIP-Datei
unzip Tag-4-spring-boot-Spring-Web-MVC-master.zip
cd Tag-4-spring-boot-Spring-Web-MVC-master
```

### Schritt 2: Dependencies installieren

```bash
mvn clean install
```

### Schritt 3: Anwendung starten

**Option 1: Mit Maven**
```bash
mvn spring-boot:run
```

**Option 2: Mit IDE**
- Öffne das Projekt in deiner IDE
- Führe `HelloWorldApiApplication.java` aus

**Option 3: Als JAR**
```bash
mvn clean package
java -jar target/springboot-basic-tag4-1.0.0.jar
```

### Schritt 4: Im Browser öffnen

```
http://localhost:8080/persons
```

✅ **Du solltest die Personen-Liste mit 3 Test-Personen sehen!**

---

## 💻 Verwendung

### Personen-Liste anzeigen

```
GET http://localhost:8080/persons
```

Zeigt alle Personen in einer übersichtlichen Tabelle.

### Person-Details anzeigen

```
GET http://localhost:8080/persons/{id}
```

Beispiel: `http://localhost:8080/persons/1`

### Neue Person erstellen

1. Klicke auf **"+ Neue Person hinzufügen"**
2. Fülle das Formular aus (Pflichtfelder beachten!)
3. Klicke auf **"Speichern"**

**Validation wird automatisch ausgeführt!**

### Person bearbeiten

1. Klicke auf **"Bearbeiten"** in der Liste oder Details-Seite
2. Ändere die Daten
3. Klicke auf **"Änderungen speichern"**

**Pre-Filled Form mit existierenden Daten!**

### Person löschen

1. Öffne die Details-Seite
2. Klicke auf **"Löschen"**
3. Bestätige im Dialog

**Sicherheits-Dialog verhindert versehentliches Löschen!**

---

## ✅ Validation

### Standard-Validators

| Feld | Regel | Fehlermeldung |
|------|-------|---------------|
| **Vorname** | `@NotBlank` | "Vorname darf nicht leer sein" |
|  | `@Size(min=2, max=50)` | "Vorname: 2-50 Zeichen" |
|  | `@Pattern(nur Buchstaben)` | "Vorname darf nur Buchstaben enthalten" |
| **Nachname** | `@NotBlank` | "Nachname darf nicht leer sein" |
|  | `@Size(min=2, max=50)` | "Nachname: 2-50 Zeichen" |
|  | `@Pattern(nur Buchstaben)` | "Nachname darf nur Buchstaben enthalten" |
| **E-Mail** | `@NotBlank` | "E-Mail darf nicht leer sein" |
|  | `@Email` | "Bitte gültige E-Mail eingeben" |
| **Telefon** | `@ValidGermanPhone` | "Ungültige deutsche Telefonnummer" |

### Custom Validator: @ValidGermanPhone

**Erlaubte Formate:**
- `+49-151-12345678`
- `0151-12345678`
- `+49 151 12345678`
- `0151/12345678`

**Implementation:**
```java
@ValidGermanPhone
private String phone;
```

**Validator-Logik:**
- Null oder leer = valid (nutze `@NotBlank` für Pflicht)
- Entfernt Whitespace, `-`, `/` für Validierung
- Prüft Format: `+49` oder `0` am Anfang
- Mindestens 4, maximal 20 Zeichen nach Präfix

### Whitespace-Trimming

**Automatisch mit `@InitBinder`:**
```java
@InitBinder
public void initBinder(WebDataBinder binder) {
    StringTrimmerEditor stringTrimmer = new StringTrimmerEditor(true);
    binder.registerCustomEditor(String.class, stringTrimmer);
}
```

**Was macht das?**
- Trimmt automatisch alle String-Felder
- `true` = leere Strings werden zu `null` (wichtig für `@NotBlank`!)
- Beispiel: `"  Max  "` wird zu `"Max"`

---

## 🔧 Error-Handling

### Custom Error Pages

| HTTP Status | Template | Beschreibung |
|-------------|----------|--------------|
| **404** | `error/404.html` | Seite/Person nicht gefunden |
| **500** | `error/500.html` | Interner Server-Fehler |
| **Andere** | `error/generic.html` | Fallback für alle anderen Fehler |

### Implementation

**CustomErrorController:**
```java
@Controller
public class CustomErrorController implements ErrorController {
    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());
            if (statusCode == 404) return "error/404";
            if (statusCode == 500) return "error/500";
        }
        return "error/generic";
    }
}
```

### Validation Errors

**Im Controller:**
```java
@PostMapping("/persons/new")
public String createPerson(@Valid @ModelAttribute Person person, 
                          BindingResult result) {
    if (result.hasErrors()) {
        return "person-form"; // Zeigt Formular mit Fehlern
    }
    // Speichern...
}
```

**Im Template:**
```html
<input type="text" th:field="*{firstname}" 
       th:class="${#fields.hasErrors('firstname')} ? 'error' : ''" />
<span class="error-message" 
      th:if="${#fields.hasErrors('firstname')}" 
      th:errors="*{firstname}"></span>
```

---

## 🌐 Endpunkte

### HTML-Interface (PersonViewController)

| Methode | URL | Beschreibung |
|---------|-----|--------------|
| `GET` | `/persons` | Liste aller Personen |
| `GET` | `/persons/{id}` | Details einer Person |
| `GET` | `/persons/new` | Formular zum Erstellen |
| `POST` | `/persons/new` | Neue Person speichern |
| `GET` | `/persons/{id}/edit` | Formular zum Bearbeiten |
| `POST` | `/persons/{id}/edit` | Person aktualisieren |
| `POST` | `/persons/{id}/delete` | Person löschen |

### Error-Handling

| URL | Beschreibung |
|-----|--------------|
| `/error` | Automatische Fehlerbehandlung |

---

## 🎓 Best Practices

### 1. Service-Wiederverwendung

**Best Practice: Ein Service, mehrere Interfaces!**

```java
// PersonService wird von BEIDEN genutzt:
// - PersonController (REST API)
// - PersonViewController (HTML Interface)
@Service
public class PersonService {
    // Business-Logik einmal implementieren
    // Beide Controller nutzen sie!
}
```

### 2. Validation Separation

**Trenne Annotation und Logik:**
```java
// Annotation
@ValidGermanPhone
private String phone;

// Validator (wiederverwendbar!)
public class GermanPhoneValidator implements ConstraintValidator<...> {
    // Logik hier
}
```

### 3. Error-Messages User-Friendly

```java
@NotBlank(message = "Vorname darf nicht leer sein")
// Statt: "firstname: must not be blank"
```

### 4. Whitespace-Trimming

```java
@InitBinder
public void initBinder(WebDataBinder binder) {
    StringTrimmerEditor stringTrimmer = new StringTrimmerEditor(true);
    binder.registerCustomEditor(String.class, stringTrimmer);
}
```

### 5. Custom Error Pages

```java
@Controller
public class CustomErrorController implements ErrorController {
    @RequestMapping("/error")
    public String handleError(...) {
        // Custom Error Pages statt Whitelabel
    }
}
```

---

## 🐛 Troubleshooting

### Problem: Port 8080 bereits belegt

**Lösung 1: Port ändern**
```properties
# application.properties
server.port=8081
```

**Lösung 2: Prozess beenden**
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

### Problem: Validation funktioniert nicht

**Prüfe:**
1. Ist `spring-boot-starter-validation` in `pom.xml`?
2. Steht `@Valid` vor `@ModelAttribute`?
3. Steht `BindingResult` direkt nach `@Valid`?

```java
// ✅ Richtig
@PostMapping("/persons/new")
public String createPerson(@Valid @ModelAttribute Person person, 
                          BindingResult result) { ... }

// ❌ Falsch
public String createPerson(@Valid @ModelAttribute Person person, 
                          Model model, BindingResult result) { ... }
```

### Problem: CSS wird nicht geladen

**Prüfe:**
1. Ist `style.css` in `src/main/resources/static/css/`?
2. Nutzt du `th:href="@{/css/style.css}"`?
3. Browser-Cache leeren: `Strg + F5`

### Problem: Thymeleaf findet Template nicht

**Prüfe:**
1. Template in `src/main/resources/templates/`?
2. Dateiendung `.html`?
3. Return-String ohne `.html`: `return "persons-list"`

### Problem: Custom Validator wird nicht erkannt

**Prüfe:**
1. `@Constraint(validatedBy = GermanPhoneValidator.class)` korrekt?
2. Validator implementiert `ConstraintValidator<ValidGermanPhone, String>`?
3. Package-Name korrekt?

---

## 📚 Weiterführende Ressourcen

### Offizielle Dokumentation
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
- [Thymeleaf Documentation](https://www.thymeleaf.org/documentation.html)
- [Jakarta Bean Validation](https://jakarta.ee/specifications/bean-validation/3.0/)

### Empfohlene Tutorials
- [Spring Boot Thymeleaf Form Handling](https://www.codejava.net/frameworks/spring-boot/spring-boot-thymeleaf-form-handling-tutorial)
- [Introduction to Thymeleaf in Spring](https://www.baeldung.com/thymeleaf-in-spring-mvc)
- [Getting Started with Forms in Spring MVC](https://www.baeldung.com/spring-mvc-form-tutorial)

---

## 📝 Lizenz

Dieses Projekt ist Teil der **Spring Boot Basic** Kursreihe von **Java Fleet Systems Consulting** und steht für Lernzwecke zur Verfügung.

---

## 👨‍💻 Autor

**Elyndra Valen**  
Senior Entwicklerin bei Java Fleet Systems Consulting  
📧 elyndra.valen@java-fleet.com

---

## 🎯 Nächster Schritt

Bereit für **Tag 5**?

👉 **[Tag 5: Konfiguration & Logging](https://www.java-developer.online/tag-5-konfiguration-logging-2/)**

Was du lernen wirst:
- `application.properties` richtig nutzen
- Profile (dev, prod) verstehen
- Logging konfigurieren (Logback)
- Environment-spezifische Konfiguration
- `@Value` und `@ConfigurationProperties`

---

## ⭐ Support

Bei Fragen oder Problemen:
1. Überprüfe das [Troubleshooting](#troubleshooting)
2. Schau dir den [Blogbeitrag Tag 4](https://www.java-developer.online/tag-4-thymeleaf-forms-mvc-pattern/) an
3. Kontaktiere uns: elyndra@java-developer.online

---

**Happy Coding! 💙**  
*Keep learning, keep growing!*
