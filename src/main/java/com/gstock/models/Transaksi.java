package com.gstock.models;

import java.sql.Timestamp;

public class Transaksi {
    private String transaksiId;
    private String username;
    private Timestamp tanggalTransaksi;
    private double totalAmount;

    public Transaksi(String transaksiId, String username, double totalAmount, Timestamp tanggalTransaksi) {
        this.transaksiId = transaksiId;
        this.username = username;
        this.tanggalTransaksi = tanggalTransaksi;
        this.totalAmount = totalAmount;
    }

    public String getTransaksiId() {
        return transaksiId;
    }

    public void setTransaksiId(String transaksiId) {
        this.transaksiId = transaksiId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Timestamp getTanggalTransaksi() {
        return tanggalTransaksi;
    }

    public void setTanggalTransaksi(Timestamp tanggalTransaksi) {
        this.tanggalTransaksi = tanggalTransaksi;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
