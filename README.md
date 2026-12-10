# Serveur de Tchat Multi-Clients en Java

Application de messagerie instantanée en ligne de commande basée sur une architecture client-serveur TCP multithread en Java.

## Fonctionnalités

* **Connexion multi-clients :** Le serveur gère plusieurs utilisateurs simultanément via des threads dédiés.
* **Diffusion en temps réel :** Chaque message envoyé par un utilisateur est retransmis à l'ensemble des autres clients connectés.
* **Gestion des pseudonymes :** Choix d'un pseudo à la connexion (par défaut `Anonyme`) et possibilité de le modifier à tout moment.
* **Notifications système :** Annonce automatique des connexions, changements de pseudo et déconnexions dans le salon.
* **Interface asynchrone :** Le client utilise un thread démon dédié à l'écoute des messages entrants pour permettre la lecture et l'écriture simultanées.

## Structure du projet

* `ServeurTchat.java` : Point d'entrée du serveur. Écoute sur le port `6000` et instancie un thread pour chaque nouvelle connexion entrante.
* `GerantClientTchat.java` : Gère le cycle de vie d'un client côté serveur (attribution du pseudo, interprétation des commandes, diffusion des messages et nettoyage à la déconnexion).
* `ClientTchat.java` : Point d'entrée du client. Établit la connexion TCP avec le serveur et lit les saisies clavier de l'utilisateur.
* `LecteurClient.java` : Thread client chargé d'afficher en continu les messages reçus depuis le serveur.

## Prérequis

* **Java Development Kit (JDK)** 8 ou supérieur.

## Compilation et exécution

### 1. Compilation

Compilez l'ensemble des fichiers sources depuis le répertoire du projet :

```bash
javac *.java
