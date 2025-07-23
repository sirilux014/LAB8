package com.example.lab3;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Date;
import java.util.List;

public class NoteMapper {

    static Gson gson = new Gson();

    // OOP -> Entity
    public static NoteEntity toEntity(Note note) {
        if (note instanceof TextNote) {
            return new NoteEntity(
                    note.title,
                    "text",
                    null,
                    ((TextNote) note).getTextContent(),
                    new Date(),
                    note.user.getUser(),
                    note.user.getStudentId(),
                    note.user.getEmail()
            );
        } else if (note instanceof CheckListNote) {
            String jsonItems = gson.toJson(((CheckListNote) note).getItems());
            return new NoteEntity(
                    note.title,
                    "checklist",
                    jsonItems,
                    null,
                    new Date(),
                    note.user.getUser(),
                    note.user.getStudentId(),
                    note.user.getEmail()
            );
        }
        return null;
    }

    // Entity -> OOP
    public static Note fromEntity(NoteEntity entity) {
        User user = new User(entity.username, entity.studentId, entity.email);
        if (entity.type.equals("text")) {
            return new TextNote(
                    entity.title,
                    entity.createdDate.toString(),
                    user
            );
        } else if (entity.type.equals("checklist")) {
            List<String> items = gson.fromJson(entity.checklistItemsJson, new TypeToken<List<String>>() {}.getType());
            return new CheckListNote(
                    entity.title,
                    entity.createdDate.toString(),
                    items,
                    user
            );
        }
        return null;
    }
}