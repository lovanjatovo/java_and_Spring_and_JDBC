package com.example.HelloWorld.model;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

public class User extends UserDTO{
    public User(int id, String firstName, String lastName, String userName, String email, UserStatus status) {
        super(id, firstName, lastName, userName, email, status);
    }
    private List<Note>userNote;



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
