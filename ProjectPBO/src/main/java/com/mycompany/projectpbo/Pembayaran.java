/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectpbo;

public class Pembayaran {

    private int total;
    private boolean lunas;

    public Pembayaran(String namaPelanggan) {
        this.total = 0;
        this.lunas = false;
        System.out.println("Pembayaran atas nama " + namaPelanggan + " dibuat.");
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void bayar(int uang) throws UangKurangException {
        if (total == 0) {
            System.out.println("Belum ada tagihan.");
            return;
        }
        if (uang < total) {
            throw new UangKurangException(
                    "Uang pembayaran Rp" + uang + " kurang Rp" + (total - uang) + " dari tagihan Rp" + total + ".");
        }
        lunas = true;
        System.out.println("Pembayaran berhasil. Kembalian : Rp" + (uang - total));
    }

    public void tampilkanStatus() {
        System.out.println("Total Tagihan : Rp" + total);
        System.out.println("Status Bayar  : " + (lunas ? "LUNAS" : "BELUM LUNAS"));
    }
}
    

