/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum3;

/**
 *
 * @author GHARIZA
 */

public class KaryawanFreelance {
    private String idKaryawan;
    private String namaKaryawan;
    private String jabatan;
    private double upahPerJam;

    public KaryawanFreelance(String id, String nama, String jabatan, double upah) {
        this.idKaryawan = id;
        this.namaKaryawan = nama;
        this.jabatan = jabatan;
        this.upahPerJam = upah;
    }

    public String getIdKaryawan() { return idKaryawan; }
    public void setIdKaryawan(String id) { this.idKaryawan = id; }

    public String getNamaKaryawan() { return namaKaryawan; }
    public void setNamaKaryawan(String nama) { this.namaKaryawan = nama; }

    public String getJabatan() { return jabatan; }
    public void setJabatan(String jabatan) { this.jabatan = jabatan; }

    public double getUpahPerJam() { return upahPerJam; }
    public void setUpahPerJam(double upah) { this.upahPerJam = upah; }

    public double hitungGaji(int jamKerja) {
        return upahPerJam * jamKerja;
    }

    public double hitungGaji(double jamKerja) {
        return upahPerJam * jamKerja;
    }

    public double hitungGaji(int jamKerja, double bonusProject) {
        return (upahPerJam * jamKerja) + bonusProject;
    }
}

