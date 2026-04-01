package model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "compte_bancaire")
public class CompteBancaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulaire;

    @Column(nullable = false)
    private BigDecimal solde;

    public CompteBancaire() {
    }

    public CompteBancaire(String titulaire, BigDecimal solde) {
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public Long getId() {
        return id;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }
}