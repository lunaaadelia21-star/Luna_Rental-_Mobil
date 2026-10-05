package com.mycompany.projectpbo;

public class MobilListrik extends Mobil implements Perawatan {

    private int kapasitasBaterai;
    private int totalBayar;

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