/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.projectpbo.controller;

import com.mycompany.projectpbo.model.*;
import com.mycompany.projectpbo.view.RentalView;
import javafx.scene.control.Alert;

public class RentalController {

    private final RentalView view;
    private final Montir montirAktif;
    private Pelanggan pelangganAktif;
    private Mobil mobilAktif;

    public RentalController(RentalView view) {
        this.view = view;
        this.montirAktif = new Montir("Andi");
        aturEvent();
        perbaruiInformasi();
    }

    private void aturEvent() {
        view.getCmbJenisMobil().setOnAction(event -> perbaruiInputJenisMobil());
        view.getBtnBuatSewa().setOnAction(event -> simpanData());
        view.getBtnResetForm().setOnAction(event -> resetForm());
        view.getBtnTampilkanPenyewa().setOnAction(event -> tampilkanDataPenyewa());
        view.getBtnTampilkanMobil().setOnAction(event -> tampilkanInfoMobil());
        view.getBtnTampilkanPembayaran().setOnAction(event -> tampilkanPembayaran());
        view.getBtnBersihkanOutput().setOnAction(event -> view.clearOutput());
        view.getBtnProsesBayar().setOnAction(event -> prosesBayar());
        view.getBtnBeriNilaiKondisi().setOnAction(event -> beriNilaiKondisi(view.getTxtNilaiKondisi().getText()));
        view.getTxtNilaiKondisi().setOnAction(event -> beriNilaiKondisi(view.getTxtNilaiKondisi().getText()));
        view.getBtnRawatMobil().setOnAction(event -> perawatanMobil());
        perbaruiInputJenisMobil();
    }

    private void perbaruiInputJenisMobil() {
        boolean isDiesel = "MobilDiesel".equals(view.getCmbJenisMobil().getValue());
        view.getTxtJumlahSolar().setDisable(!isDiesel);
        view.getTxtKapasitasBaterai().setDisable(isDiesel);
        if (isDiesel) {
            view.getTxtKapasitasBaterai().clear();
        } else {
            view.getTxtJumlahSolar().clear();
        }
    }

    private void simpanData() {
        String nama = view.getTxtNamaPenyewa().getText().trim();
        String telp = view.getTxtNoTelepon().getText().trim();
        String merk = view.getTxtMerkMobil().getText().trim();
        String plat = view.getTxtPlatMobil().getText().trim();
        String tarifText = view.getTxtTarifPerHari().getText().trim();
        String lamaText = view.getTxtLamaSewa().getText().trim();

        if (nama.isEmpty() || telp.isEmpty() || merk.isEmpty() || plat.isEmpty()
                || tarifText.isEmpty() || lamaText.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Validasi Form", "Semua kolom wajib diisi.");
            view.setStatus("Gagal: masih ada kolom kosong.");
            return;
        }

        if (!telp.matches("\\d{8,15}")) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "No. Telepon Tidak Valid", "No. telepon harus berupa 8 sampai 15 digit angka.");
            view.setStatus("Gagal: format no. telepon tidak valid.");
            return;
        }

        int tarif;
        int lama;
        try {
            tarif = Integer.parseInt(tarifText);
            lama = Integer.parseInt(lamaText);
        } catch (NumberFormatException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Input Angka Tidak Valid", "Tarif per hari dan lama sewa harus berupa bilangan bulat.");
            view.setStatus("Gagal: tarif atau lama sewa bukan angka bulat.");
            return;
        }

        if (tarif <= 0 || lama <= 0) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Nilai Tidak Valid", "Tarif per hari dan lama sewa harus lebih dari 0.");
            view.setStatus("Gagal: tarif atau lama sewa di luar batas.");
            return;
        }

        Mobil mobil;
        if ("MobilDiesel".equals(view.getCmbJenisMobil().getValue())) {
            String solarText = view.getTxtJumlahSolar().getText().trim();
            double solar = 0.0;
            if (!solarText.isEmpty()) {
                try {
                    solar = Double.parseDouble(solarText);
                } catch (NumberFormatException e) {
                    view.tampilkanAlert(Alert.AlertType.WARNING, "Input Solar Tidak Valid", "Jumlah solar harus berupa angka.");
                    view.setStatus("Gagal: jumlah solar bukan angka.");
                    return;
                }
            }
            mobil = new MobilDiesel(nama, merk, plat, tarif, lama, solar);
        } else {
            String bateraiText = view.getTxtKapasitasBaterai().getText().trim();
            int baterai = 0;
            if (!bateraiText.isEmpty()) {
                try {
                    baterai = Integer.parseInt(bateraiText);
                } catch (NumberFormatException e) {
                    view.tampilkanAlert(Alert.AlertType.WARNING, "Input Baterai Tidak Valid", "Kapasitas baterai harus berupa bilangan bulat.");
                    view.setStatus("Gagal: kapasitas baterai bukan bilangan bulat.");
                    return;
                }
            }
            mobil = new MobilListrik(nama, merk, plat, tarif, lama, baterai);
        }

        pelangganAktif = new Pelanggan(nama, telp);
        pelangganAktif.sewaMobil(mobil);
        mobilAktif = mobil;

        perbaruiInformasi();
        view.setStatus("Data sewa berhasil disimpan.");
        view.appendOutput("Data sewa " + nama + " (" + merk + " - " + plat + ") berhasil disimpan.\n\n");
        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Data sewa telah diperbarui.");
    }

    private void tampilkanDataPenyewa() {
        if (pelangganAktif == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Data Belum Ada", "Belum ada data penyewa yang tersimpan.");
            view.setStatus("Gagal: data penyewa belum ada.");
            return;
        }

        String mobilInfo = mobilAktif != null
                ? mobilAktif.getMerkMobil() + " (" + mobilAktif.getPlatMobil() + ")"
                : "Belum ada";

        view.appendOutput("=== DATA PENYEWA ===\n");
        view.appendOutput("Nama Penyewa : " + pelangganAktif.getNama() + "\n");
        view.appendOutput("No. Telepon  : " + pelangganAktif.getNoTelepon() + "\n");
        view.appendOutput("Mobil Disewa : " + mobilInfo + "\n\n");
        view.setStatus("Data penyewa berhasil ditampilkan.");
    }

    private void tampilkanInfoMobil() {
        if (mobilAktif == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Data Belum Ada", "Belum ada mobil yang disewa.");
            view.setStatus("Gagal: info mobil belum ada.");
            return;
        }

        mobilAktif.tampilkanIdentitas();
        view.appendOutput("=== INFO MOBIL ===\n");
        view.appendOutput("Jenis Mobil  : " + mobilAktif.getClass().getSimpleName() + "\n");
        view.appendOutput("Penyewa      : " + mobilAktif.getNamaPenyewa() + "\n");
        view.appendOutput("Merk Mobil   : " + mobilAktif.getMerkMobil() + "\n");
        view.appendOutput("Plat Mobil   : " + mobilAktif.getPlatMobil() + "\n");
        view.appendOutput("Tarif / Hari : Rp" + mobilAktif.getTarifPerHari() + "\n");
        view.appendOutput("Lama Sewa    : " + mobilAktif.getLamaSewa() + " hari\n");

        if (mobilAktif instanceof MobilDiesel) {
            view.appendOutput("Jumlah Solar : " + ((MobilDiesel) mobilAktif).getJumlahSolar() + " liter\n");
        } else if (mobilAktif instanceof MobilListrik) {
            view.appendOutput("Baterai      : " + ((MobilListrik) mobilAktif).getKapasitasBaterai() + " kWh\n");
        }

        view.appendOutput("\n");
        view.setStatus("Info mobil berhasil ditampilkan.");
    }

    private void tampilkanPembayaran() {
        if (pelangganAktif == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Data Belum Ada", "Belum ada data pembayaran.");
            view.setStatus("Gagal: data pembayaran belum ada.");
            return;
        }

        pelangganAktif.tampilkanPembayaran();
        Pembayaran pembayaran = pelangganAktif.getPembayaran();
        view.appendOutput("=== INFORMASI PEMBAYARAN ===\n");
        view.appendOutput("Pelanggan    : " + pelangganAktif.getNama() + "\n");
        view.appendOutput("Total Tagihan: Rp" + pembayaran.getTotal() + "\n");
        view.appendOutput("Status Bayar : " + (pembayaran.isLunas() ? "LUNAS" : "BELUM LUNAS") + "\n\n");
        view.setStatus("Informasi pembayaran berhasil ditampilkan.");
    }

    private void prosesBayar() {
        if (pelangganAktif == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Data Belum Ada", "Simpan data sewa terlebih dahulu sebelum membayar.");
            view.setStatus("Gagal: belum ada data sewa.");
            return;
        }

        String uangText = view.getTxtUangBayar().getText().trim();
        if (uangText.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Validasi Pembayaran", "Kolom pembayaran wajib diisi.");
            view.setStatus("Gagal: nominal pembayaran kosong.");
            return;
        }

        int uang;
        try {
            uang = Integer.parseInt(uangText);
        } catch (NumberFormatException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Nominal Tidak Valid", "Nominal pembayaran harus berupa bilangan bulat.");
            view.setStatus("Gagal: nominal pembayaran bukan angka bulat.");
            return;
        }

        try {
            int total = pelangganAktif.getPembayaran().getTotal();
            pelangganAktif.bayar(uang);
            perbaruiInformasi();
            view.clearUangBayar();
            view.setStatus("Pembayaran berhasil diproses.");
            view.appendOutput(
                    "Pembayaran Rp" + uang + " berhasil (Tagihan: Rp" + total + ", Kembalian: Rp" + Math.max(0, uang - total) + ").\n\n"
            );
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Pembayaran telah diproses.");
        } catch (UangKurangException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Pembayaran Kurang", e.getMessage());
            view.setStatus("Gagal: uang pembayaran kurang.");
            view.appendOutput("Gagal membayar: " + e.getMessage() + "\n\n");
        }
    }

    private void beriNilaiKondisi(String inputNilai) {
        if (mobilAktif == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Data Belum Ada", "Belum ada mobil yang disewa.");
            view.setStatus("Gagal: belum ada mobil disewa.");
            return;
        }

        if (!(mobilAktif instanceof PenilaianKondisi)) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Tidak Didukung", "Mobil yang dipilih tidak mendukung PenilaianKondisi.");
            view.setStatus("Gagal: mobil tidak mendukung penilaian kondisi.");
            return;
        }

        String nilaiText = inputNilai.trim();
        if (nilaiText.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Validasi Nilai", "Kolom nilai kondisi wajib diisi.");
            view.setStatus("Gagal: nilai kondisi kosong.");
            return;
        }

        int nilai;
        try {
            nilai = Integer.parseInt(nilaiText);
        } catch (NumberFormatException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Nilai Tidak Valid", "Nilai kondisi harus berupa angka bulat 0 sampai 100.");
            view.appendOutput("Input nilai kondisi harus berupa angka.\n\n");
            view.setStatus("Gagal: nilai kondisi bukan angka bulat.");
            return;
        }

        try {
            ((PenilaianKondisi) mobilAktif).beriPenilaianKondisi(nilai);
            view.clearNilaiKondisi();
            view.setStatus("Nilai kondisi berhasil dicatat.");
            view.appendOutput("Nilai kondisi " + mobilAktif.getMerkMobil() + " : " + nilai + "\n\n");
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Nilai kondisi berhasil dicatat.");
        } catch (NilaiTidakValidException e) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Nilai Tidak Valid", e.getMessage());
            view.appendOutput("Gagal memberi nilai: " + e.getMessage() + "\n\n");
            view.setStatus("Gagal: nilai di luar batas.");
        }
    }

    private void perawatanMobil() {
        if (mobilAktif == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Data Belum Ada", "Belum ada mobil yang bisa dirawat.");
            view.setStatus("Gagal: belum ada mobil untuk dirawat.");
            return;
        }

        if (mobilAktif instanceof Perawatan) {
            ((Perawatan) mobilAktif).lakukanPerawatan();
        }
        montirAktif.melayani(pelangganAktif);
        view.setStatus("Perawatan mobil oleh " + montirAktif.getNama() + " selesai.");
        view.appendOutput("Montir " + montirAktif.getNama() + " merawat " + mobilAktif.getMerkMobil() + ".\n\n");
        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Perawatan mobil selesai dilakukan.");
    }

    private void resetForm() {
        view.resetFormInput();
        view.setStatus("Form input sewa berhasil direset.");
    }

    private void perbaruiInformasi() {
        if (pelangganAktif == null) {
            view.tampilkanInformasi("-", "-", "Belum ada", "Rp0", "BELUM LUNAS");
            return;
        }

        String mobilInfo = "Belum ada";
        if (pelangganAktif.getMobilSewa() != null) {
            Mobil m = pelangganAktif.getMobilSewa();
            mobilInfo = m.getMerkMobil() + " (" + m.getPlatMobil() + ")";
        }

        view.tampilkanInformasi(
                pelangganAktif.getNama(),
                pelangganAktif.getNoTelepon(),
                mobilInfo,
                "Rp" + pelangganAktif.getPembayaran().getTotal(),
                pelangganAktif.getPembayaran().isLunas() ? "LUNAS" : "BELUM LUNAS"
        );
    }
}