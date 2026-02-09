package com.example.apptp8.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.apptp8.R;
import com.example.apptp8.database.TacheDAO;
import com.example.apptp8.models.Tache;

public class AddEditTacheActivity extends AppCompatActivity {
    private int tacheId = -1; // -1 signifie mode AJOUT

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        EditText etTitre = findViewById(R.id.etTitre);
        EditText etDesc = findViewById(R.id.etDescription);
        EditText etDate = findViewById(R.id.etDate);
        CheckBox cbStatut = findViewById(R.id.cbStatut);
        Button btnSave = findViewById(R.id.btnSave);
        TextView tvHeader = findViewById(R.id.tvHeader);

        // Vérifier si on est en mode MODIFICATION
        if (getIntent().hasExtra("id")) {
            tacheId = getIntent().getIntExtra("id", -1);
            tvHeader.setText("Modifier la tâche");
            etTitre.setText(getIntent().getStringExtra("titre"));
            etDesc.setText(getIntent().getStringExtra("desc"));
            etDate.setText(getIntent().getStringExtra("date"));
            String statut = getIntent().getStringExtra("statut");
            cbStatut.setChecked("Terminé".equals(statut));
        }

        btnSave.setOnClickListener(v -> {
            String titre = etTitre.getText().toString();
            String desc = etDesc.getText().toString();
            String date = etDate.getText().toString();
            String statut = cbStatut.isChecked() ? "Terminé" : "À faire";

            if (titre.isEmpty()) {
                Toast.makeText(this, "Titre requis", Toast.LENGTH_SHORT).show();
                return;
            }

            TacheDAO dao = new TacheDAO(this);
            Tache tache = new Tache(titre, desc, date, statut);

            if (tacheId == -1) {
                // Mode AJOUT
                dao.insertTache(tache);
                Toast.makeText(this, "Tâche ajoutée", Toast.LENGTH_SHORT).show();
            } else {
                // Mode MODIFICATION
                tache.setId(tacheId);
                dao.updateTache(tache);
                Toast.makeText(this, "Tâche modifiée", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }
}