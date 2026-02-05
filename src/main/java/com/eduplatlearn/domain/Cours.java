package com.eduplatlearn.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cours")
public class Cours  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private String niveau;

    @Column(nullable = false)
    private Boolean publie = false;

    @ManyToMany(mappedBy = "cours")
    private List<Enseignant> enseignants = new ArrayList<>();

    @OneToMany(mappedBy = "cours")
    private List<Module> modules = new ArrayList<>();

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Cours() {
        // requis par JPA
    }

    public Cours(String titre, String description, String niveau) {
        this.titre = titre;
        this.description = description;
        this.niveau = niveau;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
        if (this.publie == null) {
            this.publie = false;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public String getNiveau() { return niveau; }
    public Boolean getPublie() { return publie; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    // Optionnel à ce stade : méthode métier simple (sans persistance)
    public void publier() {
        this.publie = true;
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Enseignant> getEnseignants() {
        return enseignants;
    }
}
