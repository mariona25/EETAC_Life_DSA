# EETAC-Life — Segona Iteració
---

## 📝 Segon Mínim — EJ2: Consultes (Guillem Crespí)

**Data del mínim:** 17 de desembre de 2026

Implementació de la funcionalitat de **consultes (*Questions*)** sobre el projecte del grup, amb petició REST mitjançant **Retrofit** a un endpoint *dummy* (sense persistència en base de dades).

- **Repositori Android (branca del mínim):** [EETAC_Life_DSA_Android (GuillemCrespiTerrasa_Minim2)](https://github.com/sara2294/EETAC_Life_DSA_Android/tree/GuillemCrespiTerrasa_Minim2)
- **Repositori Backend (branca del mínim):** `GuillemCrespiTerrasa_Minim2`

### Fitxers creats i modificats

#### Backend (`EETAC_Life_DSA`)
- **Nous:**
    - `src/main/java/edu/upc/dsa/domain/models/Question.java` — Model amb els camps `idQuestion`, `date`, `title`, `message` i `sender`.
    - `src/main/java/edu/upc/dsa/services/QuestionService.java` — Servei REST *dummy* amb l'endpoint `POST /question` (valida camps obligatoris i mostra la consulta per consola).

#### Android (`EETAC_Life_DSA_Android`)
- **Nous:**
    - `app/src/main/java/edu/upc/dsa/eetaclife/models/Question.java` — Model de dades per serialitzar/deserialitzar el JSON amb Retrofit.
    - `app/src/main/java/edu/upc/dsa/eetaclife/QuestionActivity.java` — Activitat que recull les dades del formulari, gestiona l'estat de càrrega (`loadingOverlay`) i fa la crida `POST /question` amb Retrofit.
    - `app/src/main/res/layout/activity_question.xml` — Disseny de la pantalla *Ask a Question* coherent amb l'estil visual de l'aplicació.
- **Modificats:**
    - `app/src/main/java/edu/upc/dsa/eetaclife/api/EetacApiService.java` — Afegit el mètode `@POST("question") Call<Question> sendQuestion(@Body Question question);`.
    - `app/src/main/AndroidManifest.xml` — Registrada l'activitat `.QuestionActivity`.
    - `app/src/main/res/layout/activity_inicio.xml` — Afegit el botó `btnGoToQuestion` (*Ask a Question*).
    - `app/src/main/java/edu/upc/dsa/eetaclife/InicioActivity.java` — Afegit el `setOnClickListener` per obrir `QuestionActivity`.

### Estat de la implementació
- **Què funciona:** El formulari d'Android valida que no hi hagi camps buits, envia la consulta al backend amb Retrofit (`POST /question`), el servidor la rep correctament (retornant `201 Created`) i la imprimeix per consola (`Nova consulta: Question [...]`).
- **Què queda pendent:** La persistència de les consultes a la base de dades MariaDB i la llista/visualització de consultes enviades (no requerides en aquest mínim, ja que l'endpoint és *dummy*).

### Evidències de funcionament
- Petició provada correctament tant des de **Swagger** com des de l'**emulador d'Android**.
- Registre verificat a la consola d'IntelliJ en enviar una consulta des de l'app.
- **Captures de pantalla adjuntes:** S'adjunten les evidències (captures de pantalla) al fitxer `.zip` de l'entrega feta al campus virtual **Atenea**.
---
**EETAC-Life** és un videojoc desenvolupat com a projecte de l'assignatura **Disseny i Serveis d'Aplicacions (DSA)** de l'EETAC (UPC).

Aquest repositori correspon a l'entrega de la **Segona Iteració**, que consolida la base construïda durant la primera fase i incorpora les noves funcionalitats, millores i integracions desenvolupades a partir del 25 de novembre.

---

## 👥 Equip de desenvolupament (Grup 5)

- **Guillem Crespí**
- **Mariona Garcia**
- **Sara Osorio**
- **Miquel Àngel Martínez**

---

## 🚀 Funcionalitats implementades

### Fase 1: Primera Iteració (Base del projecte)
- **Backend i API REST (Java + Maven):**
    - Configuració de l'estructura base del servidor (`edu.upc.dsa`) amb domini, serveis i gestió d'excepcions.
    - Connexió funcional amb la base de dades **MariaDB** (`dsa_projecte`).
- **Interfície Web (HTML / CSS):**
    - Vistes principals: inici (`index.html`), registre (`register.html`), inici de sessió (`login.html`), perfil d'usuari (`profile.html`) i botiga (`shop.html`).
- **Aplicació Android:**
    - Implementació inicial de les pantalles d'inici (*Home*), botiga (*Shop*) i perfil (*Profile*) i connexió inicial amb l'API.

### Fase 2: Segona Iteració (Novetats a partir del 25 de novembre)
- **Persistència i Base de Dades:**
    - Ampliació i integració completa de les consultes i operacions contra MariaDB.
- **Lògica del joc i Serveis REST:**
    - Desenvolupament de nous *endpoints* i millores en la gestió d'usuaris, partides i inventari/botiga.
- **Clients Web i Android:**
    - Connexió completa amb els nous serveis del backend i millores en la navegació i experiència d'usuari.

---

## 🛠️ Tecnologies utilitzades

- **Backend:** Java, Maven, JDBC, MariaDB
- **Frontend Web:** HTML5, CSS3, JavaScript
- **Mòbil:** Android (Java)
- **Control de versions:** Git / GitHub

---

## ⚙️ Requisits i posada en marxa

1. **Base de dades:**
- Assegura't de tenir un servidor **MariaDB** actiu al port `3306` amb una base de dades anomenada `dsa_projecte`.
- Revisa les credencials de connexió a `src/main/java/edu/upc/dsa/util` (o `TestDB.java`) si cal adaptar l'usuari o la contrasenya local.
2. **Backend:**
- Obre el projecte amb **IntelliJ IDEA**, carrega les dependències de `pom.xml` i executa la classe principal `Main.java`.
3. **Client Web / Android:**
- Obre els fitxers HTML des del navegador o executa el mòdul d'Android des d'Android Studio / emulador apuntant a l'adreça local de l'API.

---

## 📌 Historial de versions (Tags)

- **`Primera-Iteracio`:** Estat base del projecte, connexió amb MariaDB, vistes web principals i connexió inicial d'Android (fins al 24 de novembre).
- **`Segona-Iteracio`:** Versió actual amb la persistència completa, nous serveis de joc i integració avançada dels clients.

