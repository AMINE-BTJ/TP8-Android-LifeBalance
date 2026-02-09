package com.example.apptp8.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.apptp8.R;
import com.example.apptp8.adapters.TacheAdapter;
import com.example.apptp8.database.TacheDAO;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerTaches);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditTacheActivity.class);
            startActivity(intent);
        });
    }

    // Rafraîchir la liste quand on revient sur l'écran (après ajout/modif)
    @Override
    protected void onResume() {
        super.onResume();
        TacheDAO dao = new TacheDAO(this);
        TacheAdapter adapter = new TacheAdapter(dao.getAllTaches(), this);
        recyclerView.setAdapter(adapter);
    }
}