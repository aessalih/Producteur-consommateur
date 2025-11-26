# Producteur-Consommateur

## Description du projet:

Cet exemple présente une application producteur–consommateur construite avec Spring Boot et Kafka, entièrement dockerisée.
L’application démarre automatiquement Kafka et le service Spring Boot grâce au fichier docker-compose.yml.
Elle illustre les principes essentiels:

* envoi de messages via un producteur,
* consommation de messages via un consommateur Kafka.

## Comment exécuter le projet:
### 1- Prérequis
* Docker
* Docker compose
### 2- Lancer le projet:
Depuis la racine du projet:
```bash
docker compose up --build -d
```
Cela va démarrer automatiquement:
* Kafka
* L'application Spring Boot(Producteur-Consommateur)
### 3- Tester le Producteur:
Envoyez un message via un simple `curl`:
```bash
curl "http://localhost:8080/rest/api/produceMessage?message=HelloWorld"
```
### 4- Voir les messages consommés:
Les messages consommés apparaîtront dans les logs du conteneur:
```bash
docker logs -f app
```
### 5- Arrêter les conteneurs:
```bash
docker compose down
```