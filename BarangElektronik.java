/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum3;

/**
 *
 * @author GHARIZA
 */
public class BarangElektronik {
    private String kodeBarang;
    private String namaBarang;
    private double hargaSatuan;
    private int jumlahBeli;

    public BarangElektronik(String kode, String nama, double harga, int jumlah) {
        this.kodeBarang = kode;
        this.namaBarang = nama;
        this.hargaSatuan = harga;
        this.jumlahBeli = jumlah;
    }

    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String kode) { this.kodeBarang = kode; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String nama) { this.namaBarang = nama; }

    public double getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(double harga) { this.hargaSatuan = harga; }

    public int getJumlahBeli() { return jumlahBeli; }
    public void setJumlahBeli(int jumlah) { this.jumlahBeli = jumlah; }

    public double hitungTotalHarga() {
        return hargaSatuan * jumlahBeli;
    }
}

