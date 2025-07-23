package com.example.lab4;

import android.content.Context;
import android.util.Log;
import android.view.View;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.lab4.Converters;
import com.example.lab4.NoteDao;
import com.example.lab4.NoteEntity;

@Database(entities = {NoteEntity.class}, version = 1)
@TypeConverters({Converters.class})
public abstract class AddDatabase extends RoomDatabase {
    public abstract NoteDao noteDao();

    private static volatile AddDatabase INSTANCE;
    public static final String FORCE_COMPILE = "trigger Room compiler";


    public static AddDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            Log.i("AppDatabase","AAAAAA");
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AddDatabase.class,
                            "note_database"
                    )
                    .build();
        }
        return INSTANCE;
    }

}
