**🌍 TP Aviation – Partie 3**

**Visualisation 3D + API AviationStack + Affichage des vols**

**✈️ 1. Objectif de la Partie 3**

Cette troisième partie du TP étend les fonctionnalités des parties précédentes en ajoutant une dimension temps réel grâce à l’utilisation d’une API externe (AviationStack).
L’objectif est de :
- Afficher la Terre en 3D (héritée de la partie 2)
- Localiser un aéroport en cliquant sur la sphère
- Interroger une API en ligne pour récupérer les vols arrivant à cet aéroport
- Afficher les aéroports de départ de ces vols sous forme de sphères jaunes
- Gérer le JSON renvoyé par l’API
- Intégrer le tout dans une interface JavaFX fluide et interactive

Cette partie combine donc :
- JavaFX 3D
- API REST
- Parsing JSON
- Multithreading
- Interaction utilisateur

**🧱 2. Structure du projet**


tp_1/ │ ├── src/ │ ├── Aeroport.java │ ├── World.java │ ├── Earth.java │ ├── Interface.java │ ├── Flight.java │ └── JsonFlightFillerOracle.java │ ├── data/ │ ├── airport-codes no comma.csv │ └── earth.jpg │ └── README.md

**🛫 3. Description des classes**

**🔹 Aeroport.java :**
- Représente un aéroport (nom, latitude, longitude, code IATA)
- Méthode calculDistance() pour calculer la distance entre deux aéroports
- Utilisée partout dans le projet

**🔹 World.java :** 
- Charge les aéroports depuis le fichier CSV
- Filtre les large_airport
- Méthodes principales :
- - findByCode(code)
- - findNearest(lat, lon)
- - distance(...)
- Sert de base de données interne pour l’application

**🔹 Earth.java :**
- Affiche une Terre 3D texturée
- Rotation continue grâce à un AnimationTimer
- Conversion latitude/longitude → coordonnées 3D
- Affichage de sphères :
- - Rouge : aéroport cliqué
- - Jaune : aéroports de départ des vols trouvés

**🔹 Interface.java (classe principale JavaFX) :**

Fonctionnalités :
- Affichage de la Terre 3D
- Zoom avec la souris
- Clic droit → localisation d’un aéroport
- Appel API AviationStack dans un thread séparé
- Parsing JSON
- Affichage des vols en jaune

- Workflow :

1- L’utilisateur clique sur la Terre

2- Conversion du point 3D → latitude/longitude

3- Recherche de l’aéroport le plus proche

4-Affichage d’une sphère rouge

5-Appel API : http://api.aviationstack.com/v1/flights?arr_iata=CODE

6-Parsing JSON → liste de Flight

7- Affichage des aéroports de départ en jaune

🔹 Flight.java : 

- Représente un vol :
- - aéroport de départ
- - aéroport d’arrivée
- - nom de la compagnie
- Utilisé pour afficher les sphères jaunes

**🔹 JsonFlightFillerOracle.java :** 
- Analyse la réponse JSON de l’API AviationStack
- Récupère :
- - code IATA départ
- - code IATA arrivée
- - nom de la compagnie
- Convertit en objets Flight
- Gère les cas d’erreur :
- - champ data absent
- - tableau vide
- - aéroports inconnus

**🌐 4. Fonctionnement global**

1- Lancement de l’application JavaFX

2- Affichage de la Terre en rotation

3- L’utilisateur clique droit sur un point

4-Le programme :
- calcule latitude/longitude
- trouve l’aéroport le plus proche
- affiche une sphère rouge

5- Un thread parallèle interroge l’API AviationStack

6- Les vols trouvés sont convertis en objets Flight 

7- Les aéroports de départ sont affichés en jaune sur la Terre

**📊 5. Résultats obtenus**
- La Terre tourne en continu
- Le zoom fonctionne correctement
- Le clic droit affiche dans la console :

**Nearest airport: Paris Charles de Gaulle (CDG) [49.0097, 2.5479]** 
**Vols trouvés : 12**

- Une sphère rouge apparaît sur l’aéroport cliqué
- Plusieurs sphères jaunes apparaissent autour du globe, représentant les aéroports de départ des vols arrivant à cet aéroport

**🧠 6. Analyse et interprétation**

Cette partie du TP démontre :
- l’intégration d’une API REST dans une application Java
- l’utilisation de threads pour éviter de bloquer l’interface graphique
- la manipulation de JSON avec javax.json
- la visualisation 3D interactive
- la combinaison de données réelles (API + CSV)

Le résultat final est une application 3D dynamique, capable d’afficher en temps réel les vols arrivant dans n’importe quel grand aéroport du monde.