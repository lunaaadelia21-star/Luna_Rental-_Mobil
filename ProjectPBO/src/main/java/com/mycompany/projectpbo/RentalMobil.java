/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projectpbo;

public class RentalMobil {

    public static void main(String[] args) {

        Mobil[] daftar = new Mobil[2];

        daftar[0] = new MobilListrik(
                "Luna",
                "BYD Toyota",
                "BE 0985 RJ",
                500000,
                3,
                72
        );

        daftar[1] = new MobilDiesel(
                "Danes",
                "Inova Reborn",
                "BE 7798 LA",
                800000,
                2,
                20.5
        );
        
        for (Mobil m : daftar) {
            m.tampilkanIdentitas();
            m.tampilkanData();
            
            if (m instanceof Perawatan p) {
                p.lakukanPerawatan();
                p.tampilkanJadwal();
            }
            System.out.println();
        }

        MobilDiesel diesel = (MobilDiesel) daftar[1];
        diesel.beriPenilaianKondisi(85);
        System.out.println();
        diesel.beriPenilaianKondisi(120);
    }
}