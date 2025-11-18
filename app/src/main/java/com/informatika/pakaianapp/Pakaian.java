package com.informatika.pakaianapp;

public class Pakaian {

    private String nama;
    private String kategori;
    private int harga;

    public Pakaian(String nama, String kategori, int harga) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }
    public String getNama() {
        return nama;
    }
    public String getKategori() {
        return kategori;
    }
    public int getHarga() {
        return harga;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
    public void setHarga(int harga) {
        this.harga = harga;
    }
}
