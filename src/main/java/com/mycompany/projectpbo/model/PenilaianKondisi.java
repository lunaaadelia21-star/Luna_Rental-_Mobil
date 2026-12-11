/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.projectpbo.model;

import com.mycompany.projectpbo.model.NilaiTidakValidException;

/**
 *
 * @author Hype
 */
public interface PenilaianKondisi {
    
    int NILAI_MAKSIMAL = 100;
    
    void beriPenilaianKondisi(int nilai) throws NilaiTidakValidException;
    
}
