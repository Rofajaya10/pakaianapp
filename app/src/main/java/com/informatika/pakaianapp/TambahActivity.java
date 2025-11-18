package com.informatika.pakaianapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;

public class TambahActivity extends AppCompatActivity {

    EditText etNama, etKategori, etHarga;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah);

        etNama = findViewById(R.id.etNama);
        etKategori = findViewById(R.id.etKategori);
        etHarga = findViewById(R.id.etHarga);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {

            String nama = etNama.getText().toString();
            String kategori = etKategori.getText().toString();
            String hargaStr = etHarga.getText().toString();

            if (nama.isEmpty() || kategori.isEmpty() || hargaStr.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua data!", Toast.LENGTH_SHORT).show();
                return;
            }

            int harga = Integer.parseInt(hargaStr);

            ArrayList<Pakaian> list = PakaianStorage.load(this);
            list.add(new Pakaian(nama, kategori, harga));
            PakaianStorage.save(this, list);

            Toast.makeText(this, "Berhasil disimpan!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
