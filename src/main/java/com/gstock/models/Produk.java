package com.gstock.models;

import java.sql.Timestamp;

public class Produk {
    private String produkId;
    private String kategoriId;
    private String stokId;
    private String namaProduk;
    private String kategoriProduk;
    private double harga;
    private int stok;
    private Timestamp lastUpdate;

    public Produk(String produkId, String namaProduk, String kategoriProduk, int stok, double harga) {
        this.produkId = produkId;
        this.namaProduk = namaProduk;
        this.kategoriProduk = kategoriProduk;
        this.stok = stok;
        this.harga = harga;
    }

    public Produk(String produkId, String kategoriId, String stokId, String namaProduk, String kategoriProduk,
            int stok, double harga, Timestamp lastUpdate) {
        this.produkId = produkId;
        this.kategoriId = kategoriId;
        this.stokId = stokId;
        this.namaProduk = namaProduk;
        this.kategoriProduk = kategoriProduk;
        this.stok = stok;
        this.harga = harga;
        this.lastUpdate = lastUpdate;
    }

    public String getProdukId() {
        return produkId;
    }

    public void setProdukId(String produkId) {
        this.produkId = produkId;
    }

    public String getStokId() {
        return stokId;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public String getKategoriProduk() {
        return kategoriProduk;
    }

    public void setKategoriProduk(String kategoriProduk) {
        this.kategoriProduk = kategoriProduk;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public String getKategoriId() {
        return kategoriId;
    }

    public void setKategoriId(String kategoriId) {
        this.kategoriId = kategoriId;
    }

    public Timestamp getLastUpdate() {
        return lastUpdate;
    }
}