Lab 19 — Room, MVVM, Repository, ViewModel, LiveData et RecyclerView
Ce projet illustre une architecture MVVM complète avec Room pour la persistance locale des données, affichées dans un RecyclerView.

Fonctionnalités

Ajouter une note (titre + contenu)
Afficher toutes les notes dans une liste
Supprimer une note (appui long)
Vider toutes les notes d'un coup


Architecture

Note — entité Room représentant une note
NoteDao — interface d'accès à la base de données
NoteDatabase — instance singleton de la base Room
NoteRepository — couche intermédiaire entre le ViewModel et la base
NoteViewModel — expose les données à l'UI via LiveData
NoteAdapter — adaptateur RecyclerView pour afficher les notes
MainActivity — interface utilisateur



<img width="296" height="611" alt="image" src="https://github.com/user-attachments/assets/580989e6-acaf-41a6-ae5a-907dc908dbe4" />
