/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum3;

/**
 *
 * @author GHARIZA
 */
public class MainKaryawan {
    public static void main(String[] args) {
        KaryawanFreelance karyawan1 = new KaryawanFreelance("FRL-10", "Andi", "Web Programmer", 100000);
        KaryawanFreelance karyawan2 = new KaryawanFreelance("FRL-11", "Budi", "UI/UX Designer", 85000);

        System.out.println("--- Data Karyawan 1 ---");
        System.out.println("Nama: " + karyawan1.getNamaKaryawan());
        System.out.println("Jabatan: " + karyawan1.getJabatan());
        System.out.println("Upah/Jam: Rp " + karyawan1.getUpahPerJam());
        System.out.println("Gaji Pokok (40 jam): Rp " + karyawan1.hitungGaji(40));
        System.out.println("Bonus Project: Rp 500000.0");
        System.out.println("Total Gaji Akhir: Rp " + karyawan1.hitungGaji(40, 500000));

        System.out.println("\n--- Data Karyawan 2 ---");
        System.out.println("Nama: " + karyawan2.getNamaKaryawan());
        System.out.println("Jabatan: " + karyawan2.getJabatan());
        System.out.println("Upah Awal/Jam: Rp " + karyawan2.getUpahPerJam());
        karyawan2.setUpahPerJam(90000);
        System.out.println("-> Upah dinaikkan menjadi: Rp " + karyawan2.getUpahPerJam());
        System.out.println("Total Gaji Akhir (35.5 jam): Rp " + karyawan2.hitungGaji(35.5));
    }
}