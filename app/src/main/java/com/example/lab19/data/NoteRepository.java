package com.example.lab19.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.lab19.data.local.Note;
import com.example.lab19.data.local.NoteDao;
import com.example.lab19.data.local.NoteDatabase;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NoteRepository {

    private final NoteDao monDao;
    private final LiveData<List<Note>> toutesMesNotes;
    private final ExecutorService executeur;

    public NoteRepository(Application application) {
        NoteDatabase bdd = NoteDatabase.getDatabase(application);
        monDao = bdd.noteDao();
        toutesMesNotes = monDao.recupererTout();
        executeur = Executors.newSingleThreadExecutor();
    }

    public void ajouter(Note note) {
        executeur.execute(() -> monDao.ajouter(note));
    }

    public void supprimer(Note note) {
        executeur.execute(() -> monDao.supprimer(note));
    }

    public void viderLaListe() {
        executeur.execute(monDao::viderTout);
    }

    public LiveData<List<Note>> obtenirNotes() {
        return toutesMesNotes;
    }
}
