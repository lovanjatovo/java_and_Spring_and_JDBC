package com.example.HelloWorld.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@Component  //sert à indiquer qu'une classe est un composant géré par le conteneur Spring.
// Spring détecte automatiquement cette classe au démarrage, crée un objet (un bean) et permet de
// l'injecter facilement dans d'autres classes

public class Note {
    private int id;
    private String title;
    private String content;
    private Instant createdAt;
    private Instant updatedAt;
    private boolean importance;
    private List<Tag> littleComment;

    public boolean getImportance() {
        return this.importance;
    }
}
