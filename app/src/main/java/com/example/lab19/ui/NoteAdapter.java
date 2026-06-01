package com.example.lab19.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab19.R;
import com.example.lab19.data.local.Note;

import java.util.ArrayList;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.MonViewHolder> {

    private List<Note> listeNotes = new ArrayList<>();
    private OnItemClickListener ecouteurClic;
    private OnItemLongClickListener ecouteurClicLong;

    public interface OnItemClickListener {
        void onItemClick(Note note);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Note note);
    }

    public void rafraichirListe(List<Note> notes) {
        this.listeNotes = notes;
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.ecouteurClic = listener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.ecouteurClicLong = listener;
    }

    @NonNull
    @Override
    public MonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vue = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.note_item, parent, false);
        return new MonViewHolder(vue);
    }

    @Override
    public void onBindViewHolder(@NonNull MonViewHolder holder, int position) {
        Note note = listeNotes.get(position);
        holder.titreTxt.setText(note.getTitre());
        holder.contenuTxt.setText(note.getContenu());
    }

    @Override
    public int getItemCount() {
        return listeNotes.size();
    }

    class MonViewHolder extends RecyclerView.ViewHolder {
        private final TextView titreTxt;
        private final TextView contenuTxt;

        public MonViewHolder(@NonNull View itemView) {
            super(itemView);

            // Liaison avec les nouveaux IDs de note_item.xml
            titreTxt = itemView.findViewById(R.id.vignette_titre);
            contenuTxt = itemView.findViewById(R.id.vignette_contenu);

            itemView.setOnClickListener(v -> {
                int index = getAdapterPosition();
                if (ecouteurClic != null && index != RecyclerView.NO_POSITION) {
                    ecouteurClic.onItemClick(listeNotes.get(index));
                }
            });

            itemView.setOnLongClickListener(v -> {
                int index = getAdapterPosition();
                if (ecouteurClicLong != null && index != RecyclerView.NO_POSITION) {
                    ecouteurClicLong.onItemLongClick(listeNotes.get(index));
                    return true;
                }
                return false;
            });
        }
    }
}
