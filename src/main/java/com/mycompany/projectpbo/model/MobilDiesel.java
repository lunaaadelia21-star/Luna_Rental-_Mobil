/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.projectpbo.model;
/**
 *
 * @author Hype
 */

import com.mycompany.projectpbo.model.Mobil;

public class MobilDiesel extends Mobil implements Perawatan, PenilaianKondisi {

    private double jumlahSolar;
    private int totalBayar;

    public MobilDiesel(String namaPenyewa, String merkMobil,
            String platMobil, int tarifPerHari,
            int lamaSewa, double jumlahSolar) {

        super(namaPenyewa, merkMobil, platMobil,
                tarifPerHari, lamaSewa);

        this.jumlahSolar = jumlahSolar;
        this.totalBayar = lamaSewa * tarifPerHari;
    }

    public double getJumlahSolar() {
        return jumlahSolar;
    }

    public void setJumlahSolar(double jumlahSolar) {
        this.jumlahSolar = jumlahSolar;
    }

    public int getTotalBayar() {
        return totalBayar;
    }

    public void setTotalBayar(int totalBayar) {
        this.totalBayar = totalBayar;
    }

    @Override
    public String getJenisMobil() {
        return "Mobil Diesel";
    }

    @Override
    public void lakukanPerawatan() {
        System.out.println("Perawatan mesin dan penggantian oli.");
    }

    @Override
    public void tampilkanJadwal() {
        System.out.println("Jadwal perawatan: Setiap 4 bulan");
    }

    @Override
    public void beriPenilaianKondisi(int nilai) throws NilaiTidakValidException {

        if (nilai < 0 || nilai > NILAI_MAKSIMAL) {
            throw new NilaiTidakValidException(
                    "Nilai " + nilai + " tidak valid untuk " + merkMobil + ". Nilai harus di antara 0 - " + NILAI_MAKSIMAL + ".");
        }

        System.out.println("Nilai Kondisi " + merkMobil + " : " + nilai);
    }

    public void tampilkanSolar() {
        System.out.println("Jumlah Solar : "
                + jumlahSolar + " liter");
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        tampilkanSolar();
        System.out.println("Total Bayar : Rp" + totalBayar);
    }
}