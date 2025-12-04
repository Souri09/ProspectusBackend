package com.sesame.prospection.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Objectif implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String month;
    private String year;
    @ElementCollection
    @CollectionTable(
            name = "objectif_values",
            joinColumns = @JoinColumn(name = "objectif_id")
    )
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "type")
    @Column(name = "value")
    private Map<Type, Integer> values = new HashMap<>();

}
