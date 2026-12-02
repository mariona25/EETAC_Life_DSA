# EETAC-Life — Primera Iteració

**EETAC-Life** és un videojoc desenvolupat com a projecte de l'assignatura **Disseny i Serveis d'Aplicacions (DSA)** de l'EETAC (UPC).

Aquest repositori correspon a l'entrega de la **Primera Iteració**, que estableix l'arquitectura base del projecte, la connexió amb la base de dades i les primeres pantalles tant de la versió web com de l'aplicació mòbil Android.

---

## 👥 Equip de desenvolupament (Grup 5)

* **Guillem Crespí**
* **Mariona Garcia**
* **Sara Osorio**
* **Miquel Àngel Martínez**

---

## 🚀 Funcionalitats implementades (Primera Iteració)

* **Backend i API REST (Java + Maven):**
    * Configuració de l'estructura base del servidor (`edu.upc.dsa`) amb domini, serveis i gestió d'excepcions.
    * Connexió funcional amb la base de dades **MariaDB** (`dsa_projecte`).
* **Interfície Web (HTML / CSS):**
    * Pàgina d'inici (`index.html`), registre (`register.html`), inici de sessió (`login.html`), perfil d'usuari (`profile.html`) i botiga (`shop.html`).
* **Aplicació Android:**
    * Implementació inicial de les pantalles d'inici (*Home*), botiga (*Shop*) i perfil (*Profile*).
    * Integració i reparació de la connexió entre el client Android i l'API del servidor.

---

## 🛠️ Tecnologies utilitzades

* **Backend:** Java, Maven, JDBC, MariaDB
* **Frontend Web:** HTML5, CSS3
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

## 📌 Estat de les versions

* **`Primera-Iteracio`:** Estat base del projecte, connexió amb MariaDB, vistes web principals i connexió inicial d'Android (fins al 24 de novembre).
* **`Segona-Iteracio`:** Evolució i noves funcionalitats posteriors al 25 de novembre.