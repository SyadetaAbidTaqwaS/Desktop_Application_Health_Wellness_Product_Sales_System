package com.gstock.models;

public class DetailTransaksi {
    private String detailTransaksiId;
    private String transaksiId;
    private String produkId;
    private String paketId;
    private String namaProduk;
    private int jumlah;
    private double subTotal;
    private double unitPrice;

    public DetailTransaksi(String namaProduk, int jumlah, double subTotal, double unitPrice) {
        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
        this.subTotal = subTotal;
        this.unitPrice = unitPrice;
    }

    public String getDetailTransaksiId() {
        return detailTransaksiId;
    }

    public void setDetailTransaksiId(String detailTransaksiId) {
        this.detailTransaksiId = detailTransaksiId;
    }

    public String getTransaksiId() {
        return transaksiId;
    }

    public void setTransaksiId(String transaksiId) {
        this.transaksiId = transaksiId;
    }

    public String getProdukId() {
        return produkId;
    }

    public void setProdukId(String produkId) {
        this.produkId = produkId;
    }

    public String getPaketId() {
        return paketId;
    }

    public void setPaketId(String paketId) {
        this.paketId = paketId;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public double getSubtotal() {
        return subTotal;
    }

    public void setSubtotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }
}
