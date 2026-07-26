# Projet Performances Sportives

## Membres

- Arezki Kerrouche
- Nom de ton partenaire

## Description

Cette application Java permet de gérer et d'analyser les performances sportives d'athlètes.

Le programme utilise :
- l'héritage ;
- une classe abstraite ;
- une interface ;
- des collections ArrayList ;
- des exceptions personnalisées ;
- la lecture d'un fichier CSV ;
- la génération d'un rapport TXT.

## Fonctionnalités

- Chargement des performances depuis un fichier CSV.
- Calcul de la moyenne de chaque athlète.
- Calcul de la meilleure performance.
- Calcul de la progression.
- Classement des athlètes.
- Affichage des statistiques.
- Génération d'un rapport texte.

## Structure du projet

- Athlete.java
- Coureur.java
- Nageur.java
- Cycliste.java
- Performance.java
- GestionAthletes.java
- LecteurCSV.java
- GenerateurRapport.java
- Main.java

## Principes SOLID utilisés

### SRP (Single Responsibility Principle)

Chaque classe possède une responsabilité unique.

Exemples :

- Athlete représente un athlète.
- GestionAthletes gère la liste des athlètes.
- LecteurCSV lit le fichier CSV.
- GenerateurRapport crée le rapport.

### OCP (Open Closed Principle)

Pour ajouter un nouveau sport, il suffit de créer une nouvelle classe qui hérite de Athlete.

Aucune modification importante n'est nécessaire dans le reste du projet.

## Exécution

Lancer simplement :

Main.java