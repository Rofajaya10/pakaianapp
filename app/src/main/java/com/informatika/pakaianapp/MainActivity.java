package com.informatika.pakaianapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView textTotal;
    FloatingActionButton fabAdd;

    ArrayList<Pakaian> list = new ArrayList<>();
    PakaianAdapter adapter;

    @Override
    protected void onResume() {
        super.onResume();

        list = PakaianStorage.load(this);
        adapter = new PakaianAdapter(this, list);
        recyclerView.setAdapter(adapter);

        textTotal.setText("Total item: " + list.size());
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        textTotal = findViewById(R.id.textTotal);
        fabAdd = findViewById(R.id.fabAdd);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TambahActivity.class);
            startActivity(intent);
        });
    }
}
