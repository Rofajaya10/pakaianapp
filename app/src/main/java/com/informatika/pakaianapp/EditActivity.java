package com.informatika.pakaianapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;

public class EditActivity extends AppCompatActivity {

    EditText etNama, etKategori, etHarga;
    Button btnUpdate, btnDelete;

    int index;
    ArrayList<Pakaian> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        etNama = findViewById(R.id.etNama);
        etKategori = findViewById(R.id.etKategori);
        etHarga = findViewById(R.id.etHarga);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        index = getIntent().getIntExtra("index", -1);

        list = PakaianStorage.load(this);

        if (index >= 0) {
            Pakaian p = list.get(index);
            etNama.setText(p.getNama());
            etKategori.setText(p.getKategori());
            etHarga.setText(String.valueOf(p.getHarga()));
        }

        btnUpdate.setOnClickListener(v -> {
            String nama = etNama.getText().toString();
            String kategori = etKategori.getText().toString();
            int harga = Integer.parseInt(etHarga.getText().toString());

            Pakaian p = list.get(index);
            p.setNama(nama);
            p.setKategori(kategori);
            p.setHarga(harga);

            PakaianStorage.save(this, list);
            Toast.makeText(this, "Data diperbarui!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            list.remove(index);
            PakaianStorage.save(this, list);
            Toast.makeText(this, "Data dihapus!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
