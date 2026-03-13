package com.faye.todolist;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Tache {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titre;
    private String description;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutTache statut=StatutTache.EN_COURS;
}
