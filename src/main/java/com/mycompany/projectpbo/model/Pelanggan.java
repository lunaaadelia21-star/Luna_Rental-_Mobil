package com.mycompany.projectpbo.model;

import java.io.Serializable;

public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nama;
    private String noTelepon;
    private Mobil mobilSewa;
    private final Pembayaran pembayaran;

    public Pelanggan(String nama, String noTelepon) {
        this.nama = nama;
        this.noTelepon = noTelepon;
        this.pembayaran = new Pembayaran(nama);
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public Mobil getMobilSewa() {
        return mobilSewa;
    }

    public Pembayaran getPembayaran() {
        return pembayaran;
    }

    public void sewaMobil(Mobil mobil) {
        this.mobilSewa = mobil;
        pembayaran.setTotal(mobil.getTarifPerHari() * mobil.getLamaSewa());
    }

    public void bayar(int uang) throws UangKurangException {
        pembayaran.bayar(uang);
    }

    public void tampilkanData() {
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("No Telepon     : " + noTelepon);
        if (mobilSewa != null) {
            System.out.println("Mobil Disewa   : " + mobilSewa.getMerkMobil()
                    + " (" + mobilSewa.getPlatMobil() + ")");
        }
    }

    public void tampilkanPembayaran() {
        pembayaran.tampilkanStatus();
    }
}