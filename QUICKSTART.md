# 🚀 Schnellstart - Spring Boot Basic Tag 4

## ⚡ In 5 Minuten startklar!

### Schritt 1: Projekt öffnen

**NetBeans:**
1. `File` → `Open Project`
2. Wähle den `Tag-4-spring-boot-Spring-Web-MVC-master` Ordner
3. Klicke auf `Open Project`

**IntelliJ IDEA:**
1. `File` → `Open`
2. Wähle den `Tag-4-spring-boot-Spring-Web-MVC-master` Ordner
3. Warte bis Maven die Dependencies lädt

**Eclipse:**
1. `File` → `Import` → `Existing Maven Projects`
2. Wähle den `Tag-4-spring-boot-Spring-Web-MVC-master` Ordner
3. Klicke auf `Finish`

**VS Code:**
1. `File` → `Open Folder`
2. Wähle den `Tag-4-spring-boot-Spring-Web-MVC-master` Ordner
3. Installiere die Extension "Spring Boot Extension Pack"

---

### Schritt 2: Dependencies installieren

```bash
mvn clean install
```

⏱️ Dauert ca. 1-2 Minuten beim ersten Mal.

---

### Schritt 3: Anwendung starten

**Mit IDE:**
- Rechtsklick auf `HelloWorldApiApplication.java`
- `Run` oder `Debug`

**Mit Maven:**
```bash
mvn spring-boot:run
```

**Mit Terminal:**
```bash
mvn clean package
java -jar target/springboot-basic-tag4-1.0.0.jar
```

---

### Schritt 4: Im Browser öffnen

```
http://localhost:8080/persons
```

✅ **Du solltest die Personen-Liste sehen!**

---

## 🎯 Was kannst du testen?

### 1. Personen-Liste anschauen
- Öffne: `http://localhost:8080/persons`
- Du siehst 3 Test-Personen

### 2. Person-Details anzeigen
- Klicke auf **"Details"** bei einer Person
- Oder öffne direkt: `http://localhost:8080/persons/1`

### 3. Neue Person erstellen
- Klicke auf **"+ Neue Person hinzufügen"**
- Fülle das Formular aus:
  - Vorname: `Max`
  - Nachname: `Mustermann`
  - E-Mail: `max@example.com`
  - Telefon: `0151-12345678` (optional)
- Klicke auf **"Speichern"**

### 4. Validation testen
- Versuche eine Person mit leerem Vornamen zu erstellen
- Versuche eine ungültige E-Mail: `max@`
- Versuche eine ungültige Telefonnummer: `123`
- Du siehst schöne Fehlermeldungen!

### 5. Person bearbeiten
- Klicke auf **"Bearbeiten"** bei einer Person
- Ändere den Namen
- Klicke auf **"Änderungen speichern"**

### 6. Person löschen
- Öffne eine Person-Detail-Seite
- Klicke auf **"Löschen"**
- Bestätige im Dialog

### 7. 404-Seite anschauen
- Öffne: `http://localhost:8080/persons/999`
- Du siehst die Custom 404-Seite

---

## 🔧 Port ändern (falls 8080 belegt)

**Option 1: In application.properties**
```properties
server.port=8081
```

**Option 2: Beim Start**
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

Dann öffne: `http://localhost:8081/persons`

---

## ❓ Probleme?

### Port 8080 schon belegt?
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

### Maven Fehler?
```bash
mvn clean install -U
```

### Browser zeigt nichts?
- Warte 10 Sekunden nach dem Start
- Browser-Cache leeren: `Strg + F5`
- Überprüfe die Console-Ausgabe

### Validation funktioniert nicht?
- Überprüfe: `@Valid` steht vor `@ModelAttribute`
- Überprüfe: `BindingResult` steht direkt nach `@Valid`

---

## 📚 Was als nächstes?

1. **Verstehe den Code:**
   - Schau dir `PersonViewController.java` an
   - Öffne `person-form.html`
   - Verstehe `ValidGermanPhone.java`

2. **Experimentiere:**
   - Füge ein neues Feld hinzu (z.B. `age`)
   - Erstelle einen Custom Validator für E-Mail
   - Ändere das CSS-Design

3. **Lies die README:**
   - Vollständige Dokumentation
   - Best Practices
   - Troubleshooting

4. **Mach die Bonus-Aufgabe:**
   - Baue ein Buchbewertungs-System
   - Details im Blogbeitrag Tag 4

---

## 🎓 Lernziele

Nach diesem Projekt kannst du:

- ✅ Thymeleaf Forms mit `th:object`, `th:field`, `th:action`
- ✅ Vollständiges CRUD implementieren
- ✅ Production-Ready Validation nutzen
- ✅ Custom Validators erstellen
- ✅ Schöne Error-Pages bauen
- ✅ Whitespace-Trimming mit `@InitBinder`
- ✅ Das MVC-Pattern verstehen

---

## 📞 Support

Fragen? Probleme?

📧 elyndra.valen@java-fleet.com  
🌐 [Java Developer Online](https://www.java-developer.online)  
📝 [Blog Tag 4](https://www.java-developer.online/tag-4-thymeleaf-forms-mvc-pattern/)

---

**Viel Erfolg! 💙**  
*Elyndra Valen, Java Fleet Systems Consulting*
