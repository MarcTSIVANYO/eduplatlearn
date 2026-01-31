package com.eduplatlearn.domain;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ressource")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "type_ressource", discriminatorType = DiscriminatorType.STRING)
public abstract class Ressource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Ressource() {
        // requis par JPA
    }

    protected Ressource(String titre) {
        this.titre = titre;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}