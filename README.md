# R5.A05 - Programmation Avancée

## Projet de site de gestion sportive Bask'Ip, avec le framework Java Spring
## Fait par TURMINE Ilyas

**Remarque** : Après discussion du 28/09/2026 et suite à une de ma part erreur, le TP1 (tag hello-world) n'est pas présent sur ce repository, cependant, il est disponible dans ce repository : https://github.com/Vozow/R5A05-hello_world

# R5A05 - Backend Bask'Ip

Backend réalisé en Java Spring en reprenant le projet backend de R4.01 (qui était en php)

## Objectif

Pouvoir réaliser différentes opérations comme : 
- **Équipe** : ajout, modification, suppression, recherche et filtre des joueurs ; commentaires (ajout, modification, suppression).
- **Matchs** : programmation, modification (score compris), suppression des matchs à venir ; filtre tous / à venir / passés.
- **Préparation** : composition de l'équipe (un titulaire et un remplaçant par poste) pour les matchs en préparation.
- **Revue** : notation des joueurs (0 à 20) pour les matchs terminés.
- **Statistiques** : statistiques d'un joueur.

Les règles métier sont vérifiées par l'API : les messages d'erreur qu'elle renvoie sont affichés tels quels.
La sécurité est également géré, un utilisateur non authentifié n'a pas accès aux données. Un utilisateur non-admin n'a pas le droit des les modifier.

## Projet Front :

R5A05-PROJET-FRONTEND : https://github.com/Vozow/R5A05-PROJET-FRONTEND