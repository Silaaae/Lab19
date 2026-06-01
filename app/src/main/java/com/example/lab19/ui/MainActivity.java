package com.example.lab19.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab19.R;
import com.example.lab19.data.local.Note;
import com.example.lab19.viewmodel.NoteViewModel;

public class MainActivity extends AppCompatActivity {

    private NoteViewModel monViewModel;
    private EditText champTitre;
    private EditText champContenu;
    private NoteAdapter monAdapteur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les nouveaux IDs personnalisés
        champTitre = findViewById(R.id.champ_titre);
        champContenu = findViewById(R.id.champ_contenu);
        Button boutonMémoriser = findViewById(R.id.bouton_mémoriser);
        Button boutonToutEffacer = findViewById(R.id.bouton_tout_effacer);

        RecyclerView listeNotesView = findViewById(R.id.ma_liste_de_notes);
        listeNotesView.setLayoutManager(new LinearLayoutManager(this));
        listeNotesView.setHasFixedSize(true);

        monAdapteur = new NoteAdapter();
        listeNotesView.setAdapter(monAdapteur);

        monViewModel = new ViewModelProvider(this).get(NoteViewModel.class);

        // Observation des changements (méthodes en français)
        monViewModel.getToutesLesNotes().observe(this, notes -> monAdapteur.rafraichirListe(notes));

        boutonMémoriser.setOnClickListener(v -> sauvegarderMaSaisie());

        boutonToutEffacer.setOnClickListener(v -> {
            monViewModel.toutEffacer();
            Toast.makeText(this, "Journal vidé !", Toast.LENGTH_SHORT).show();
        });

        monAdapteur.setOnItemLongClickListener(note -> {
            monViewModel.supprimerUneNote(note);
            Toast.makeText(this, "Note retirée", Toast.LENGTH_SHORT).show();
        });

        monAdapteur.setOnItemClickListener(note -> Toast.makeText(this, "Sujet : " + note.getTitre(), Toast.LENGTH_SHORT).show());
    }

    private void sauvegarderMaSaisie() {
        String titre = champTitre.getText().toString().trim();
        String contenu = champContenu.getText().toString().trim();

        if (titre.isEmpty() || contenu.isEmpty()) {
            Toast.makeText(this, "Merci de remplir les deux champs", Toast.LENGTH_SHORT).show();
            return;
        }

        Note nouvelleNote = new Note(titre, contenu);
        monViewModel.ajouterUneNote(nouvelleNote);

        champTitre.setText("");
        champContenu.setText("");

        Toast.makeText(this, "Pensée mémorisée !", Toast.LENGTH_SHORT).show();
    }
}
