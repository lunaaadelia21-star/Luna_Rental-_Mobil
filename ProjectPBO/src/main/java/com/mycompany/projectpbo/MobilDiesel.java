/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 */

package com.mycompany.projectpbo;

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
    public void beriPenilaianKondisi(int nilai) {

        if (nilai > NILAI_MAKSIMAL) {
            nilai = NILAI_MAKSIMAL;
        }

        System.out.println("Nilai Kondisi Mobil : " + nilai);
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