package com.eduplatlearn.domain;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "texte")
public class Texte extends Ressource {

    @Lob //
    @Column(nullable = false)
    private String contenu;

    protected Texte() {
        // requis par JPA
    }

    public Texte(String titre, Lecon lecon, String contenu) {
        super(titre, lecon);
        this.contenu = contenu;
    }

    public String getContenu() {
        return contenu;
    }
}
