/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectpbo;

/**
 *
 * @author Hype
 */
public abstract class Mobil {

    protected String namaPenyewa;
    protected String merkMobil;
    protected String platMobil;
    protected int tarifPerHari;
    protected int lamaSewaMobil;

    public Mobil(String namaPenyewa, String merkMobil, String platMobil,
                 int tarifPerHari, int lamaSewaMobil) {

        this.namaPenyewa = namaPenyewa;
        this.merkMobil = merkMobil;
        this.platMobil = platMobil;
        this.tarifPerHari = tarifPerHari;
        this.lamaSewaMobil = lamaSewaMobil;
    }

    public String getNamaPenyewa() {
        return namaPenyewa;
    }

    public String getMerkMobil() {
        return merkMobil;
    }

    public String getPlatMobil() {
        return platMobil;
    }

    public int getTarifPerHari() {
        return tarifPerHari;
    }

    public int getLamaSewa() {
        return lamaSewaMobil;
    }

    void tampilkanData() {
    }
    
    public abstract String getJenisMobil();
    
    public void tampilkanIndentitas() {
        System.out.println("Nama Penyewa : " + namaPenyewa);
        System.out.println("Jenis Mobil : " + getJenisMobil());
    }
    
    public void tampilkanIdentitas() {
        System.out.println("Nama Penyewa : " + namaPenyewa);
        System.out.println("Merk Mobil   : " + merkMobil);
        System.out.println("Plat Mobil   : " + platMobil);
        System.out.println("Tarif/Hari   : Rp" + tarifPerHari);
        System.out.println("Lama Sewa    : " + lamaSewaMobil + " hari");
    }
        
}
  

