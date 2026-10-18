package com.mycompany.projectpbo;

public class RentalMobil {

    public static void main(String[] args) {

        Pelanggan luna = new Pelanggan("Luna", "081234567890");

        System.out.println();

        MobilListrik mobilLuna = new MobilListrik(
                "Luna", "BYD Toyota", "BE 0985 RJ", 500000, 3, 72);

        MobilDiesel mobilDanes = new MobilDiesel(
                "Danes", "Inova Reborn", "BE 7798 LA", 800000, 2, 20.5);

        luna.sewaMobil(mobilLuna);

        Montir andi = new Montir("Andi");
        andi.tambahMobil(mobilLuna);
        andi.tambahMobil(mobilDanes);
        andi.tampilkanMobil();

        System.out.println();

        andi.melayani(luna);

        System.out.println();

        try {
            mobilDanes.beriPenilaianKondisi(85);
            mobilDanes.beriPenilaianKondisi(150);
        } catch (NilaiTidakValidException e) {
            System.out.println("Gagal memberi nilai: " + e.getMessage());
        } finally {
            System.out.println("Proses penilaian selesai.");
        }

        System.out.println();

        try {
            luna.bayar(1000000);
        } catch (UangKurangException e) {
            System.out.println("Gagal membayar: " + e.getMessage());
        } finally {
            System.out.println("Proses pembayaran selesai.");
        }

        System.out.println();

        try {
            luna.bayar(2000000);
        } catch (UangKurangException e) {
            System.out.println("Gagal membayar: " + e.getMessage());
        } finally {
            System.out.println("Proses pembayaran selesai.");
        }

        luna.tampilkanPembayaran();
    }
}