/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum3;

/**
 *
 * @author GHARIZA
 */
public class MainPenilaian {
    public static void main(String[] args) {
        Penilaian mhs1 = new Penilaian("Gojo", 85.0, 90.0);
        Penilaian mhs2 = new Penilaian("Geto", 70.0, 60.0);

        System.out.println("--- Laporan 1 ---");
        mhs1.cetakHasil("Pemrograman Berorientasi Objek");

        System.out.println("--- Laporan 2 ---");
        mhs2.cetakHasil(3);
    }
}