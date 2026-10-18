/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectpbo;

/**
 *
 * @author Hype
 */
import java.util.ArrayList;
import java.util.List;

public class Montir {

    private String nama;
    private List<Mobil> daftarMobil;

    public Montir(String nama) {
        this.nama = nama;
        this.daftarMobil = new ArrayList<>();
    }

    public String getNama() {
        return nama;
    }

    public void tambahMobil(Mobil mobil) {
        daftarMobil.add(mobil);
    }

    public void tampilkanMobil() {
        System.out.println(" mobil yang ditangani " + nama + ":");
        for (Mobil m : daftarMobil) {
            System.out.println("- " + m.getMerkMobil() + " (" + m.getPlatMobil() + ")");
        }
    }

    public void rawatSemuaMobil() {
        for (Mobil m : daftarMobil) {
            System.out.println(nama + " merawat " + m.getMerkMobil());
            if (m instanceof Perawatan p) {
                p.lakukanPerawatan();
            }
        }
    }

    public void melayani(Pelanggan pelanggan) {
        System.out.println("Montir "+ nama + " melayani pelanggan " + pelanggan.getNama());
    }
}
    
