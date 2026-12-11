/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.projectpbo;

import com.mycompany.projectpbo.controller.RentalController;
import com.mycompany.projectpbo.model.Mobil;
import com.mycompany.projectpbo.model.MobilDiesel;
import com.mycompany.projectpbo.model.MobilListrik;
import com.mycompany.projectpbo.model.Montir;
import com.mycompany.projectpbo.model.NilaiTidakValidException;
import com.mycompany.projectpbo.model.Pelanggan;
import com.mycompany.projectpbo.model.UangKurangException;
import com.mycompany.projectpbo.view.RentalView;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RentalMobil extends Application {

    private RentalController controller;

    @Override
    public void start(Stage primaryStage) {
        RentalView view = new RentalView();
        controller = new RentalController(view);

        Scene scene = new Scene(view.getRoot(), 1000, 820);
        primaryStage.setTitle("Sistem Rental Mobil MVC");
        primaryStage.setMinWidth(850);
        primaryStage.setMinHeight(700);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    public static void jalankanSimulasiConsole() {
        Pelanggan luna = new Pelanggan("Luna", "081234567890");

        System.out.println();

        MobilListrik mobilLuna = new MobilListrik(
                "Luna", "BYD Toyota", "BE 0985 RJ", 500000, 3, 72);

        MobilDiesel mobilDanes = new MobilDiesel(
                "Danes", "Inova Reborn", "BE 7798 LA", 800000, 2, 20.5);

        luna.sewaMobil(mobilLuna);

        Montir andi = new Montir("Andi");
        andi.tambahMobil(mobilLuna);
        andi.tambahMobil(mobilDanes);
        andi.tampilkanMobil();

        System.out.println();

        andi.melayani(luna);

        System.out.println();

        try {
            mobilDanes.beriPenilaianKondisi(85);
            mobilDanes.beriPenilaianKondisi(150);
        } catch (NilaiTidakValidException e) {
            System.out.println("Gagal memberi nilai: " + e.getMessage());
        } finally {
            System.out.println("Proses penilaian selesai.");
        }

        System.out.println();

        try {
            luna.bayar(1000000);
        } catch (UangKurangException e) {
            System.out.println("Gagal membayar: " + e.getMessage());
        } finally {
            System.out.println("Proses pembayaran selesai.");
        }

        System.out.println();

        try {
            luna.bayar(2000000);
        } catch (UangKurangException e) {
            System.out.println("Gagal membayar: " + e.getMessage());
        } finally {
            System.out.println("Proses pembayaran selesai.");
        }

        luna.tampilkanPembayaran();

        System.out.println("\n=== MENYIMPAN FILE TEKS ===");

        try (BufferedWriter writer
                = new BufferedWriter(new FileWriter("data_mobil.txt"))) {

            writer.write("DATA MOBIL");
            writer.newLine();

            writer.write("Penyewa : " + mobilLuna.getNamaPenyewa());
            writer.newLine();

            writer.write("Merk    : " + mobilLuna.getMerkMobil());
            writer.newLine();

            writer.write("Plat    : " + mobilLuna.getPlatMobil());
            writer.newLine();

            writer.write("Tarif   : " + mobilLuna.getTarifPerHari());
            writer.newLine();

            System.out.println("Data berhasil disimpan ke file.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }

        System.out.println("\n=== MEMBACA FILE TEKS ===");

        try (BufferedReader reader
                = new BufferedReader(new FileReader("data_mobil.txt"))) {

            String baris;

            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        System.out.println("\n=== SERIALIZATION ===");

        try (ObjectOutputStream output
                = new ObjectOutputStream(
                        new FileOutputStream("mobil.ser"))) {

            output.writeObject(mobilLuna);

            System.out.println("Objek mobil berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan objek: " + e.getMessage());
        }

        System.out.println("\n=== DESERIALIZATION ===");

        try (ObjectInputStream input
                = new ObjectInputStream(
                        new FileInputStream("mobil.ser"))) {

            Mobil data = (Mobil) input.readObject();

            System.out.println("Objek mobil berhasil dibaca.");
            data.tampilkanIdentitas();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Gagal membaca objek: " + e.getMessage());
        }

        ArrayList<Mobil> daftarMobil = new ArrayList<>();

        MobilDiesel mobilBudi = new MobilDiesel(
                "Budi", "Avanza", "BE 1234 AB", 400000, 1, 15.0);

        daftarMobil.add(mobilLuna);
        daftarMobil.add(mobilDanes);
        daftarMobil.add(mobilBudi);

        System.out.println("\n=== DAFTAR MOBIL ===");

        for (Mobil mobil : daftarMobil) {
            mobil.tampilkanIdentitas();
            System.out.println("--------------------");
        }

        System.out.println("Jumlah mobil: " + daftarMobil.size());

        HashMap<String, Integer> tarifMobil = new HashMap<>();

        tarifMobil.put(mobilLuna.getPlatMobil(), mobilLuna.getTarifPerHari());
        tarifMobil.put(mobilDanes.getPlatMobil(), mobilDanes.getTarifPerHari());
        tarifMobil.put(mobilBudi.getPlatMobil(), mobilBudi.getTarifPerHari());

        System.out.println("\n=== TARIF MOBIL ===");

        System.out.println("Tarif " + mobilLuna.getMerkMobil() + ": "
                + tarifMobil.get(mobilLuna.getPlatMobil()));

        tarifMobil.put(mobilLuna.getPlatMobil(), 550000);

        System.out.println("Tarif setelah diperbarui: "
                + tarifMobil.get(mobilLuna.getPlatMobil()));

        System.out.println("\n=== MENGHAPUS DATA ===");

        daftarMobil.remove(mobilBudi);
        tarifMobil.remove(mobilBudi.getPlatMobil());

        System.out.println("Jumlah mobil sekarang: " + daftarMobil.size());
        System.out.println("Jumlah data tarif sekarang: " + tarifMobil.size());
    }
}