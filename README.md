# TaskBoard — Gestionnaire de tâches (Jakarta EE / JSF)

Auteur : Abdelhadi Hammou

## Présentation du projet

TaskBoard est une application web dynamique développée en Jakarta EE (Jakarta Faces / JSF) permettant de gérer une liste de tâches. L'application propose les fonctionnalités suivantes :

* Consultation de la liste des tâches existantes.
* Ajout d'une nouvelle tâche via un formulaire dédié avec validation personnalisée des dates.
* Consultation et gestion des détails d'une tâche spécifique.

## Architecture technique

L'application repose sur une architecture MVC (Modèle-Vue-Contrôleur) basée sur Jakarta Faces (JSF), avec injection de dépendances via Jakarta CDI et persistance sur fichier plat :

### Contrôleurs / Beans managés

Les beans assurent le lien entre les vues XHTML et la couche métier, et gèrent le cycle de vie des requêtes JSF :

* `TaskListBean` : gère l'affichage de la liste globale des tâches.
* `NewTaskBean` : gère la création et la validation du formulaire d'ajout d'une nouvelle tâche.
* `DetailTaskBean` : gère l'affichage des détails et les actions sur une tâche sélectionnée.

### Modèle

* `Task` : représente une tâche (objet métier).
* `TaskRepository` : gère la persistance et les opérations CRUD sur les tâches (lecture/écriture dans le fichier `WEB-INF/tasks.txt`).

### Validation et Configuration

* `FutureOrPresentDateValidator` : validateur JSF personnalisé garantissant qu'une date saisie est présente ou future.
* `FacesActivator` : classe de configuration permettant d'activer Jakarta Faces / CDI dans l'application.
* `web.xml` & `beans.xml` : descripteurs de déploiement et d'activation de CDI.

### Vues

Les vues sont développées avec Facelets (XHTML) et stylisées avec CSS (`resources/css/style.css`) :

* `tasks.xhtml` : affiche la liste des tâches.
* `form.xhtml` : affiche le formulaire de création d'une nouvelle tâche.
* `details.xhtml` : affiche les détails d'une tâche spécifique.
* `WEB-INF/header.xhtml` & `WEB-INF/footer.xhtml` : fragments réutilisables pour l'en-tête et le pied de page.
* `index.jsp` : page d'entrée redirigeant vers la vue principale.