MINIM 2 Mariona García Marsal
SISTEMA D'INSIGNIES (BADGES)

1. Què he implementat?
He implementat la funcionalitat per consultar les insígnies (badges) de l'usuari, tant al Backend com a Android. 
He seguit la mateixa estructura que ja teníem al repositori i he fet servir Retrofit per fer la petició a la API REST.
Tal com demana l'enunciat, l'endpoint del backend és fictici i no utilitza base de dades.

2. Nova dependència afegida a build.gradle.kts (Module :App)
Per poder carregar les imatges de les insígnies a Android he afegit la llibreria Picasso al fitxer app/build.gradle.kts:
implementation("com.squareup.picasso:picasso:2.8")
Sé que en un principi no podíem afegir noves dependències, però fins ara totes les imatges de l'app (el fons de pantalla, etc) les teníem guardades en format PNG en local dins del projecte (a res/drawable). 
Com que l'endpoint de les insígnies retorna la imatge de cada badge en format URL externa, necessitava la llibreria Picasso per poder descarregar-les d'internet i mostrar-les als ImageView de la pantalla.

3. Fitxers Afegits i Modificats
BACKEND (Java / Maven)
Fitxers nous:
- Badge.java: Nova classe Badge amb atributs name (nom de la insignia) i avatar (URL de la imatge).
- BadgesService.java: Nou servei REST amb l'endpoint GET /user/{userId}/badges (com s'indica a l'enunciat). Per seguir l'arquitectura del projecte, aquest servei no té la lògica directament, sinó que crida a GameManagerImpl.getInstance().getBadges(userId) i retorna la resposta en JSON.
Fitxers modificats:
- domain/repository/GameManager.java: He afegit List<Badge> getBadges(String userId).
- domain/repository/GameManagerImpl.java: He implementat el mètode getBadges(String userId). No accedeix a la base de dades (tal com demana el mínim). El que he fet per veure que segons quin usuari retorni unes insígnies o unes altres és el següent:
Per l'usuari que ja tenia a la DB "mario", se li assignen les dues primeres insígnies ("Master del universo" i "Rey/Reina de la EETAC"). A la resta d'usuaris se'ls assignen les altres dues insígnies ("Becario enfurismado" i "El bachiller"). Això, quan ho implementem bé al nostre joc, ja farem que depengui del nombre de crèdits o de les partides que tingui l'usuari.
ANDROID (Java / XML / Gradle)
Fitxers nous:
- models/Badge.java: per poder llegir la resposta de la llista d'insígnies (name i avatar).
- eetaclife/BadgesActivity.java: Nova pantalla que mostra les insígnies. Primer obté el nom de l'usuari actual amb StudentProfileSource (aprofitant el token de sessió). Després fa la petició GET /user/{userId}/badges amb Retrofit i va pintant les insígnies a la pantalla carregant cada imatge amb Picasso. Si hi ha algun error de connexió, reutilitza ApiErrors.
- layout/activity_badges.xml: Disseny de la pantalla d'insígnies seguint el mateix estil que la resta de l'app.
- layout/item_badge.xml: Disseny de cada fila d'insígnia amb un ImageView per la imatge que ve de la URL i un TextView per al nom.
Fitxers modificats:
- app/build.gradle.kts: He afegit la dependència implementation("com.squareup.picasso:picasso:2.8") dins de dependencies.
- api/EetacApiService.java: He afegit el mètode corresponent a la nova ruta de la API REST @GET("user/{userId}/badges")
- main/AndroidManifest.xml: He registrat la nova activitat. BadgesActivity dins de application.
- layout/activity_perfil.xml: He afegit el botó btnGoToBadges ("See badges").
- eetaclife/PerfilActivity.java: He afegit el setOnClickListener al botó btnGoToBadges per obrir BadgesActivity.

4. Captures
He posat diferents captures (les de android estan fetes amb el mòbil amb el que he executat la app)
- 4 captures d'Android, on es poden veure els perfils de dos usuaris diferents "mario" i "lol" i les insígnies que té cada un (d'acord amb l'explicat en el punt 3)
- Captura de la base de dades on es veuen que els dos usuaris fets servir estan ben registrats
- Captura del main a Intellij