package com.example.HelloWorld.model;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
@Data
@Component

public class User {
    private int id;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private UserStatus status;
    private List<Note> userNote;

    public User() {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        this.email = email;
        this.status = status;
        this.userNote = userNote;
    }

    private boolean isEnabled(User me){
        if ( me.getStatus() == UserStatus.NOT_ACTIVE){
            return false;
        }
        return true;
    }

    List<Note> searchNotesByTitle(String query){
        return userNote.stream().filter(n-> n.getTitle().toLowerCase().contains(query.toLowerCase())).collect(Collectors.toList());
    }

    List<Note> searchNotesByTitleOrByContent(String query){
        return userNote.stream().filter(n -> n.getTitle().contains(query) || n.getContent().toLowerCase()
                .contains(query.toLowerCase())).collect(Collectors.toList());
    }

    private List<Note> searchNotesByImportance(boolean important){
        return userNote.stream().filter(n-> n.getImportance() == important).collect(Collectors.toList());
    }

    private List<Note> searchNotescreatedBetween(Instant start , Instant end){
        return userNote.stream().filter(n-> n
                        .getCreatedAt()
                        .isAfter(start))
                .filter(n-> n
                        .getUpdatedAt()
                        .isBefore(end))
                .collect(Collectors.toList());
    }

    private List<Note> searchNotesByTagNames(List<String> tagNames) {
        return userNote.stream()
                .filter(n -> n.getLittleComment() != null &&
                        n.getLittleComment().stream()
                                .anyMatch(tag -> tagNames.contains(tag.getName())))
                .collect(Collectors.toList());
    }

}
