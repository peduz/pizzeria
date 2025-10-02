package org.pizzeria.pizzeria.model;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Pizza {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message="Il nome non può essere nullo")
    @NotBlank(message="Il nome non può essere vuoto")
    @Column(nullable=false)
    private String nome;
    
    private String foto;

    private String descrizione;
    
    @NotNull(message="Il prezzo non può essere nullo")
    @Min(value=0, message="Il prezzo non può essere inferiore a 0")
    @Column(nullable=false)
    private BigDecimal prezzo;

    public List<Ingrediente> getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(List<Ingrediente> ingredienti) {
        this.ingredienti = ingredienti;
    }

    @OneToMany(mappedBy="pizza")
    private List<OffertaSpeciale> offerte; // new ArrayList<>();

    @ManyToMany
    @JoinTable(
        name="pizza_ingrediente",
        joinColumns=@JoinColumn(name="pizza_id"),
        inverseJoinColumns=@JoinColumn(name="ingrediente_id")
    )
    private List<Ingrediente> ingredienti;

    public Integer getId() {
        return id;
    }

    public List<OffertaSpeciale> getOfferte() {
        return offerte;
    }

    public void setOfferte(List<OffertaSpeciale> offerte) {
        this.offerte = offerte;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public BigDecimal getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
    

}
