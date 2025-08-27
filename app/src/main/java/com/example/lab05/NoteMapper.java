package com.example.lab05;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.List;
import java.util.Date;

public class NoteMapper {

    static Gson gson = new Gson();

    // OOP -> Entity
    public static NoteEntity toEntity(Note note) {
        if (note instanceof TextNote) {
            return new NoteEntity(note.getTitle(), "text", null, ((TextNote) note).getTextContent(), new Date());
        } else if (note instanceof CheckListNote) {
            String jsonItems = gson.toJson(((CheckListNote) note).getItems());
            return new NoteEntity(note.getTitle(), "checklist", jsonItems, null, new Date());
        }
        return null;
    }

    // Entity -> OOP
    public static Note fromEntity(NoteEntity entity) {
        User user = null;

        if (entity.type.equals("text")) {
            String createdDateStr = entity.createdDate != null ? entity.createdDate.toString() : null;
            return new TextNote(entity.title, createdDateStr, user);
        } else if (entity.type.equals("checklist")) {
            List<String> items = gson.fromJson(entity.checklistItemsJson, new TypeToken<List<String>>(){}.getType());
            String createdDateStr = entity.createdDate != null ? entity.createdDate.toString() : null;
            return new CheckListNote(entity.title, createdDateStr, items, user);
        }
        return null;
    }
}