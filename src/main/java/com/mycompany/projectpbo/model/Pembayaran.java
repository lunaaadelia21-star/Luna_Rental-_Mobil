package com.mycompany.projectpbo.model;

import java.io.Serializable;

public class Pembayaran implements Serializable {
    private static final long serialVersionUID = 1L;

    private int total;
    private boolean lunas;

    public Pembayaran(String namaPelanggan) {
        this.total = 0;
        this.lunas = false;
        System.out.println("Pembayaran atas nama " + namaPelanggan + " dibuat.");
    }

    public int getTotal() {
        return total;
    }

    public boolean isLunas() {
        return lunas;
    }

    public void setTotal(int total) {
        this.total = total;
        this.lunas = false;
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