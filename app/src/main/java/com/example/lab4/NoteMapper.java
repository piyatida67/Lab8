package com.example.lab4;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.Date;
import java.util.List;

/**
 * A utility class to map between the Note objects (OOP layer)
 * and NoteEntity objects (Room database).
 */
public class NoteMapper {

    static Gson gson = new Gson();

    /**
     * Converts a Note object to a NoteEntity object.
     * This is used when saving data from the application logic to the database.
     *
     * @param note The Note object to convert.
     * @return The converted NoteEntity object.
     */
    public static NoteEntity toEntity(Note note) {
        if (note instanceof TextNote) {
            TextNote textNote = (TextNote) note;
            // The createdDate is already a Date object, so we pass it directly.
            return new NoteEntity(textNote.getTitle(), "text", null, textNote.getTextContent(), textNote.getCreatedDate());
        } else if (note instanceof CheckListNote) {
            CheckListNote checklistNote = (CheckListNote) note;
            String jsonItems = gson.toJson(checklistNote.getItems());
            // The createdDate is already a Date object, so we pass it directly.
            return new NoteEntity(checklistNote.getTitle(), "checklist", jsonItems, null, checklistNote.getCreatedDate());
        }
        return null;
    }

    /**
     * Converts a NoteEntity object back to a Note object.
     * This is used when retrieving data from the database to be used in the application.
     *
     * @param entity The NoteEntity object to convert.
     * @return The converted Note object.
     */
    public static Note fromEntity(NoteEntity entity) {
        // User information is not stored in the NoteEntity, so we create a placeholder user.
        // This would need to be handled differently if user data persistence is required.
        User user = new User("Placeholder User", "N/A", "N/A");

        if (entity.type.equals("text")) {
            return new TextNote(entity.title, entity.createdDate, entity.content, user);
        } else if (entity.type.equals("checklist")) {
            List<String> items = gson.fromJson(entity.checklistItemsJson, new TypeToken<List<String>>(){}.getType());
            return new CheckListNote(entity.title, entity.createdDate, items, user);
        }
        return null;
    }
}
