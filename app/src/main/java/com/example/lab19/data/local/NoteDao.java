package com.example.lab19.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void ajouter(Note note);

    @Delete
    void supprimer(Note note);

    @Query("DELETE FROM notes_table")
    void viderTout();

    @Query("SELECT * FROM notes_table ORDER BY id DESC")
    LiveData<List<Note>> recupererTout();
}
