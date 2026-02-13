package sn.edu.isepat.vente_chaussure.entities;

import jakarta.persistence.*;
import lombok.Setter;
import lombok.Getter;


@Entity
@Getter
@Setter

public class Mark {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false,unique = true,length = 50)
    private  String nom;

    private  String description;
}
