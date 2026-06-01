package com.example.lab19.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.lab19.data.NoteRepository;
import com.example.lab19.data.local.Note;

import java.util.List;

public class NoteViewModel extends AndroidViewModel {

    private final NoteRepository monDepot;
    private final LiveData<List<Note>> toutesLesNotes;

    public NoteViewModel(@NonNull Application application) {
        super(application);
        monDepot = new NoteRepository(application);
        toutesLesNotes = monDepot.obtenirNotes();
    }

    public void ajouterUneNote(Note note) {
        monDepot.ajouter(note);
    }

    public void supprimerUneNote(Note note) {
        monDepot.supprimer(note);
    }

    public void toutEffacer() {
        monDepot.viderLaListe();
    }

    public LiveData<List<Note>> getToutesLesNotes() {
        return toutesLesNotes;
    }
}
