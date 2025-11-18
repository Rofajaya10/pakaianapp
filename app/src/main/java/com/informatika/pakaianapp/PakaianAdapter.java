package com.informatika.pakaianapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PakaianAdapter extends RecyclerView.Adapter<PakaianAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Pakaian> list;

    public PakaianAdapter(Context context, ArrayList<Pakaian> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_pakaian, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pakaian pakaian = list.get(position);

        holder.nama.setText(pakaian.getNama());
        holder.kategori.setText(pakaian.getKategori());
        holder.harga.setText("Rp " + pakaian.getHarga());

        // Saat item di-klik → buka EditActivity
        holder.card.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditActivity.class);
            intent.putExtra("index", position);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView nama, kategori, harga;
        CardView card;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            nama = itemView.findViewById(R.id.tvNama);
            kategori = itemView.findViewById(R.id.tvKategori);
            harga = itemView.findViewById(R.id.tvHarga);
            card = (CardView) itemView;
        }
    }
}
