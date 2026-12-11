/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.projectpbo.model;
/**
 *
 * @author Hype
 */
public interface Perawatan {
    
    void lakukanPerawatan();
    
    default void tampilkanJadwal() {
        System.out.println("Jadwal perawatan: Setiap 5 bulan");
    }
    
}
