package com.example.apptp8.models;

public class Tache {
    private int id;
    private String titre;
    private String description;
    private String date;
    private String statut; // "À faire" ou "Terminé"

    // Constructeur sans ID (pour la création)
    public Tache(String titre, String description, String date, String statut) {
        this.titre = titre;
        this.description = description;
        this.date = date;
        this.statut = statut;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public String getDate() { return date; }
    public String getStatut() { return statut; }

    public void setStatut(String statut) { this.statut = statut; }
}