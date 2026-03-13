/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum3;

/**
 *
 * @author GHARIZA
 */
public class MainBarang {
    public static void main(String[] args) {
        BarangElektronik barang1 = new BarangElektronik("ELK-001", "Monitor LED 24 Inch", 1500000, 2);
        BarangElektronik barang2 = new BarangElektronik("ELK-002", "Keyboard Mekanikal", 850000, 5);

        System.out.println("--- Struk Barang Pertama ---");
        System.out.println("Kode: " + barang1.getKodeBarang());
        System.out.println("Nama: " + barang1.getNamaBarang());
        System.out.println("Total Bayar: Rp " + barang1.hitungTotalHarga());

        System.out.println("\n--- Struk Barang Kedua ---");
        System.out.println("Kode: " + barang2.getKodeBarang());
        System.out.println("Nama: " + barang2.getNamaBarang());
        System.out.println("Total Bayar: Rp " + barang2.hitungTotalHarga());
    }
}
