/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectpbo;

/**
 *
 * @author Hype
 */
public class Pelanggan {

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
    
