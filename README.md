# Démo Maven - dépôt distant

Petit projet Java (une calculatrice et ses tests) pour s'exercer à construire un dépôt GitHub avec Jenkins.

## Construire à la main

```
mvnw.cmd clean package
java -jar target\demo-maven-distant-1.0.0-SNAPSHOT.jar
```

Il faut seulement Java 21 : `mvnw.cmd` télécharge Maven tout seul au premier lancement.

## Construire avec Jenkins

Créez un job **Pipeline**, choisissez **Pipeline script from SCM**, puis **Git** avec l'adresse de ce dépôt.
Jenkins suit les étapes du fichier `Jenkinsfile` : construction, tests, lancement du programme, archivage du `.jar`.

## Fichiers

| Fichier | Rôle |
|---|---|
| `pom.xml` | Description du projet pour Maven : identité, bibliothèques, construction |
| `Jenkinsfile` | Étapes exécutées par Jenkins |
| `mvnw.cmd`, `mvnw`, `.mvn/wrapper/` | Lancent Maven sans avoir à l'installer |
| `.mvn/jvm.config` | Fait utiliser à Java les certificats de Windows (nécessaire quand un antivirus inspecte les connexions HTTPS) |
| `src/main/java` | Le code du programme |
| `src/test/java` | Les tests automatiques |
