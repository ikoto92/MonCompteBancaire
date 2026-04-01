package model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "operation")
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateOperation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeOperation type;

    @Column(nullable = false)
    private BigDecimal montant;

    // Relation Many-To-One vers CompteBancaire
    @ManyToOne
    @JoinColumn(name = "compte_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnore  // ✅ évite la boucle infinie JSON
    private CompteBancaire compte;

    public Operation() {}

    public Operation(LocalDateTime dateOperation, TypeOperation type,
                     BigDecimal montant, CompteBancaire compte) {
        this.dateOperation = dateOperation;
        this.type = type;
        this.montant = montant;
        this.compte = compte;
    }

    public Long getId() { return id; }
    public LocalDateTime getDateOperation() { return dateOperation; }
    public TypeOperation getType() { return type; }
    public BigDecimal getMontant() { return montant; }
    public CompteBancaire getCompte() { return compte; }
}