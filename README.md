# EETAC-Life — Segona Iteració

**EETAC-Life** és un videojoc desenvolupat com a projecte de l'assignatura **Disseny i Serveis d'Aplicacions (DSA)** de l'EETAC (UPC).

Aquest repositori correspon a l'entrega de la **Segona Iteració**, que consolida la base construïda durant la primera fase i incorpora les noves funcionalitats, millores i integracions desenvolupades a partir del 25 de novembre.

---

## 👥 Equip de desenvolupament (Grup 5)

* **Guillem Crespí**
* **Mariona Garcia**
* **Sara Osorio**
* **Miquel Àngel Martínez**

---

## 🚀 Funcionalitats implementades

### Fase 1: Primera Iteració (Base del projecte)
* **Backend i API REST (Java + Maven):**
    * Configuració de l'estructura base del servidor (`edu.upc.dsa`) amb domini, serveis i gestió d'excepcions.
    * Connexió funcional amb la base de dades **MariaDB** (`dsa_projecte`).
* **Interfície Web (HTML / CSS):**
    * Vistes principals: inici (`index.html`), registre (`register.html`), inici de sessió (`login.html`), perfil d'usuari (`profile.html`) i botiga (`shop.html`).
* **Aplicació Android:**
    * Implementació inicial de les pantalles d'inici (*Home*), botiga (*Shop*) i perfil (*Profile*) i connexió inicial amb l'API.

### Fase 2: Segona Iteració (Novetats a partir del 25 de novembre)
* **Persistència i Base de Dades:**
    * Ampliació i integració completa de les consultes i operacions contra MariaDB.
* **Lògica del joc i Serveis REST:**
    * Desenvolupament de nous *endpoints* i millores en la gestió d'usuaris, partides i inventari/botiga.
* **Clients Web i Android:**
    * Connexió completa amb els nous serveis del backend i millores en la navegació i experiència d'usuari.

---

## 🛠️ Tecnologies utilitzades

* **Backend:** Java, Maven, JDBC, MariaDB
* **Frontend Web:** HTML5, CSS3, JavaScript
* **Mòbil:** Android (Java)
* **Control de versions:** Git / GitHub

---

## ⚙️ Requisits i posada en marxa

1. **Base de dades:**
    * Assegura't de tenir un servidor **MariaDB** actiu al port `3306` amb una base de dades anomenada `dsa_projecte`.
    * Revisa les credencials de connexió a `src/main/java/edu/upc/dsa/util` (o `TestDB.java`) si cal adaptar l'usuari o la contrasenya local.
2. **Backend:**
    * Obre el projecte amb **IntelliJ IDEA**, carrega les dependències de `pom.xml` i executa la classe principal `Main.java`.
3. **Client Web / Android:**
    * Obre els fitxers HTML des del navegador o executa el mòdul d'Android des d'Android Studio / emulador apuntant a l'adreça local de l'API.

---

## 📌 Historial de versions (Tags)

* **`Primera-Iteracio`:** Estat base del projecte, connexió amb MariaDB, vistes web principals i connexió inicial d'Android (fins al 24 de novembre).
* **`Segona-Iteracio`:** Versió actual amb la persistència completa, nous serveis de joc i integració avançada dels clients.