/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.projectpbo.model;

/**
 *
 * @author Hype
 */

public class MobilListrik extends Mobil implements Perawatan, PenilaianKondisi {

    private int kapasitasBaterai;
    private int totalBayar;
    private int nilaiKondisi = -1;

    public MobilListrik(String namaPenyewa, String merkMobil,
            String platMobil, int tarifPerHari, int lamaSewa,
            int kapasitasBaterai) {

        super(namaPenyewa, merkMobil, platMobil,
                tarifPerHari, lamaSewa);

        this.kapasitasBaterai = kapasitasBaterai;
        this.totalBayar = tarifPerHari * lamaSewa;
    }

    public int getKapasitasBaterai() {
        return kapasitasBaterai;
    }

    public void setKapasitasBaterai(int kapasitasBaterai) {
        this.kapasitasBaterai = kapasitasBaterai;
    }

    public int getTotalBayar() {
        return totalBayar;
    }

    public void setTotalBayar(int totalBayar) {
        this.totalBayar = totalBayar;
    }

    public int getNilaiKondisi() {
        return nilaiKondisi;
    }

    @Override
    public String getJenisMobil() {
        return "Mobil Listrik";
    }

    @Override
    public void lakukanPerawatan() {
        System.out.println("Perawatan baterai dan sistem listrik.");
    }

    @Override
    public void tampilkanJadwal() {
        System.out.println("Jadwal perawatan: Setiap 3 bulan");
    }

    @Override
    public void beriPenilaianKondisi(int nilai) throws NilaiTidakValidException {
        if (nilai < 0 || nilai > NILAI_MAKSIMAL) {
            throw new NilaiTidakValidException("Nilai kondisi harus antara 0 - " + NILAI_MAKSIMAL);
        }
        this.nilaiKondisi = nilai;
    }

    public void tampilkanBateraiAwal() {
        System.out.println("Kapasitas Baterai : " + kapasitasBaterai + " kWh");
    }

    public void tampilkanTotalBayar() {
        System.out.println("Total Bayar : Rp" + totalBayar);
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        tampilkanBateraiAwal();
        tampilkanTotalBayar();
    }
}