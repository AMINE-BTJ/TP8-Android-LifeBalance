package com.example.apptp8.adapters;

import android.content.Context;
import android.content.Intent;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.apptp8.R;
import com.example.apptp8.activities.AddEditTacheActivity;
import com.example.apptp8.database.TacheDAO;
import com.example.apptp8.models.Tache;
import java.util.ArrayList;

public class TacheAdapter extends RecyclerView.Adapter<TacheAdapter.TacheViewHolder> {
    private ArrayList<Tache> taches;
    private Context context;
    private TacheDAO dao;

    public TacheAdapter(ArrayList<Tache> taches, Context context) {
        this.taches = taches;
        this.context = context;
        this.dao = new TacheDAO(context);
    }

    @NonNull
    @Override
    public TacheViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_tache, parent, false);
        return new TacheViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TacheViewHolder holder, int position) {
        Tache tache = taches.get(position);
        holder.tvTitre.setText(tache.getTitre());
        holder.tvDesc.setText(tache.getDescription());
        holder.tvDate.setText(tache.getDate());


        if ("Terminé".equals(tache.getStatut())) {
            holder.ivStatut.setImageResource(android.R.drawable.checkbox_on_background);
            holder.tvTitre.setAlpha(0.5f);
        } else {
            holder.ivStatut.setImageResource(android.R.drawable.checkbox_off_background);
            holder.tvTitre.setAlpha(1.0f);
        }

        //  MODIFIER
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditTacheActivity.class);
            intent.putExtra("id", tache.getId());
            intent.putExtra("titre", tache.getTitre());
            intent.putExtra("desc", tache.getDescription());
            intent.putExtra("date", tache.getDate());
            intent.putExtra("statut", tache.getStatut());
            context.startActivity(intent);
        });

        // SUPPRIMER
        holder.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Supprimer ?")
                    .setMessage("Voulez-vous supprimer cette tâche ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        dao.deleteTache(tache.getId());
                        taches.remove(position);
                        notifyItemRemoved(position);
                        Toast.makeText(context, "Tâche supprimée", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Non", null)
                    .show();
            return true;
        });
    }

    @Override
    public int getItemCount() { return taches.size(); }

    static class TacheViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitre, tvDesc, tvDate;
        ImageView ivStatut;
        public TacheViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitre = itemView.findViewById(R.id.tvTitre);
            tvDesc = itemView.findViewById(R.id.tvDescription);
            tvDate = itemView.findViewById(R.id.tvDate);
            ivStatut = itemView.findViewById(R.id.ivStatut);
        }
    }
}