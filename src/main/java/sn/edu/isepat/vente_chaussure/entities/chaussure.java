package sn.edu.isepat.vente_chaussure.entities;


import jakarta.persistence.*;
import lombok.Setter;
import lombok.Getter;


@Entity
@Getter
@Setter


public class chaussure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer id;

    @Column(length = 100, nullable = false)
    private String nom;

    private Double prix;

    private String description;
}
