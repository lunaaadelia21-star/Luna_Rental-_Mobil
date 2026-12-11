/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectpbo.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class RentalView {

    private final BorderPane root;

    private final Label lblPelangganAktif = new Label("-");
    private final Label lblNoTeleponAktif = new Label("-");
    private final Label lblMobilDisewa = new Label("Belum ada");
    private final Label lblTotalTagihan = new Label("Rp0");
    private final Label lblStatusBayar = new Label("BELUM LUNAS");

    private final ComboBox<String> cmbJenisMobil = new ComboBox<>();
    private final TextField txtNamaPenyewa = new TextField();
    private final TextField txtNoTelepon = new TextField();
    private final TextField txtMerkMobil = new TextField();
    private final TextField txtPlatMobil = new TextField();
    private final TextField txtTarifPerHari = new TextField();
    private final TextField txtLamaSewa = new TextField();
    private final TextField txtJumlahSolar = new TextField();
    private final TextField txtKapasitasBaterai = new TextField();

    private final Button btnBuatSewa = new Button("Buat Sewa");
    private final Button btnResetForm = new Button("Reset Form");
    private final Label lblStatus = new Label("Lengkapi form, lalu tekan Buat Sewa.");

    private final Button btnTampilkanPenyewa = new Button("Tampilkan Data Penyewa");
    private final Button btnTampilkanMobil = new Button("Tampilkan Info Mobil");
    private final Button btnTampilkanPembayaran = new Button("Tampilkan Pembayaran");

    private final TextField txtUangBayar = new TextField();
    private final Button btnProsesBayar = new Button("Proses Bayar");

    private final TextField txtNilaiKondisi = new TextField();
    private final Button btnBeriNilaiKondisi = new Button("Beri Nilai Kondisi");
    private final Button btnRawatMobil = new Button("Rawat Mobil");

    private final TextArea txtOutput = new TextArea();
    private final Button btnBersihkanOutput = new Button("Bersihkan Output");

    public RentalView() {
        root = new BorderPane();
        root.setStyle("-fx-background-color: #F3F6FA;");

        Label brand = new Label("PORTAL RENTAL MOBIL");
        brand.setStyle(
                "-fx-text-fill: #99F6E4;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );

        Label title = new Label("Sistem Rental Mobil");
        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 23px;" +
                "-fx-font-weight: bold;"
        );

        Label subtitle = new Label("Kenyamanan dan Keamanan ada Prioritas kami");
        subtitle.setStyle(
                "-fx-text-fill: #D4E4EC;" +
                "-fx-font-size: 12px;"
        );

        VBox header = new VBox(7, brand, title, subtitle);
        header.setPadding(new Insets(24));
        header.setStyle(
                "-fx-background-color: #153B50;" +
                "-fx-background-radius: 14;"
        );

        VBox infoCard = buatKartu("INFORMASI PENYEWA & SEWA");
        GridPane infoGrid = new GridPane();
        infoGrid.setHgap(18);
        infoGrid.setVgap(12);
        tambahBarisInfo(infoGrid, 0, "Pelanggan Aktif", lblPelangganAktif);
        tambahBarisInfo(infoGrid, 1, "No. Telepon", lblNoTeleponAktif);
        tambahBarisInfo(infoGrid, 2, "Mobil Disewa", lblMobilDisewa);
        tambahBarisInfo(infoGrid, 3, "Total Tagihan", lblTotalTagihan);
        tambahBarisInfo(infoGrid, 4, "Status Bayar", lblStatusBayar);
        infoCard.getChildren().add(infoGrid);

        VBox formCard = buatKartu("FORM INPUT SEWA");
        cmbJenisMobil.getItems().addAll("MobilDiesel", "MobilListrik");
        cmbJenisMobil.setValue("MobilDiesel");

        txtNamaPenyewa.setPromptText("Masukkan nama penyewa");
        txtNoTelepon.setPromptText("8 - 15 digit angka");
        txtMerkMobil.setPromptText("Masukkan merk mobil");
        txtPlatMobil.setPromptText("Masukkan plat mobil");
        txtTarifPerHari.setPromptText("Masukkan tarif per hari");
        txtLamaSewa.setPromptText("Masukkan lama sewa (hari)");
        txtJumlahSolar.setPromptText("Masukkan jumlah solar (liter)");
        txtKapasitasBaterai.setPromptText("Masukkan kapasitas baterai (kWh)");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(12);

        ColumnConstraints labelColumn = new ColumnConstraints(140);
        ColumnConstraints inputColumn = new ColumnConstraints();
        inputColumn.setHgrow(Priority.ALWAYS);
        formGrid.getColumnConstraints().addAll(labelColumn, inputColumn);

        formGrid.addRow(0, new Label("Jenis Mobil:"), cmbJenisMobil);
        formGrid.addRow(1, new Label("Nama Penyewa:"), txtNamaPenyewa);
        formGrid.addRow(2, new Label("No. Telepon:"), txtNoTelepon);
        formGrid.addRow(3, new Label("Merk Mobil:"), txtMerkMobil);
        formGrid.addRow(4, new Label("Plat Mobil:"), txtPlatMobil);
        formGrid.addRow(5, new Label("Tarif / Hari:"), txtTarifPerHari);
        formGrid.addRow(6, new Label("Lama Sewa:"), txtLamaSewa);
        formGrid.addRow(7, new Label("Jumlah Solar:"), txtJumlahSolar);
        formGrid.addRow(8, new Label("Kapasitas Baterai:"), txtKapasitasBaterai);

        cmbJenisMobil.setMaxWidth(Double.MAX_VALUE);
        txtNamaPenyewa.setMaxWidth(Double.MAX_VALUE);
        txtNoTelepon.setMaxWidth(Double.MAX_VALUE);
        txtMerkMobil.setMaxWidth(Double.MAX_VALUE);
        txtPlatMobil.setMaxWidth(Double.MAX_VALUE);
        txtTarifPerHari.setMaxWidth(Double.MAX_VALUE);
        txtLamaSewa.setMaxWidth(Double.MAX_VALUE);
        txtJumlahSolar.setMaxWidth(Double.MAX_VALUE);
        txtKapasitasBaterai.setMaxWidth(Double.MAX_VALUE);

        aturGayaInput(cmbJenisMobil);
        aturGayaInput(txtNamaPenyewa);
        aturGayaInput(txtNoTelepon);
        aturGayaInput(txtMerkMobil);
        aturGayaInput(txtPlatMobil);
        aturGayaInput(txtTarifPerHari);
        aturGayaInput(txtLamaSewa);
        aturGayaInput(txtJumlahSolar);
        aturGayaInput(txtKapasitasBaterai);

        btnBuatSewa.setStyle(
                "-fx-background-color: #0D9488;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 9 18;"
        );

        btnResetForm.setStyle(
                "-fx-background-color: #E2E8F0;" +
                "-fx-text-fill: #334155;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 9 18;"
        );

        lblStatus.setWrapText(true);
        lblStatus.setStyle(
                "-fx-text-fill: #0F766E;" +
                "-fx-background-color: #EAF7F5;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 9;"
        );

        HBox formButtons = new HBox(10, btnBuatSewa, btnResetForm);
        formCard.getChildren().addAll(formGrid, formButtons, lblStatus);

        VBox aksiCard = buatKartu("AKSI RENTAL, PEMBAYARAN & PERAWATAN");

        aturGayaTombol(btnTampilkanPenyewa);
        aturGayaTombol(btnTampilkanMobil);
        aturGayaTombol(btnTampilkanPembayaran);

        FlowPane tampilkanRow = new FlowPane(10, 10);
        tampilkanRow.getChildren().addAll(
                btnTampilkanPenyewa,
                btnTampilkanMobil,
                btnTampilkanPembayaran
        );

        txtUangBayar.setPromptText("Nominal bayar");
        txtUangBayar.setPrefWidth(180);
        aturGayaInput(txtUangBayar);
        aturGayaTombol(btnProsesBayar);

        HBox bayarRow = new HBox(10, new Label("Pembayaran:"), txtUangBayar, btnProsesBayar);
        bayarRow.setAlignment(Pos.CENTER_LEFT);

        txtNilaiKondisi.setPromptText("Nilai 0 - 100");
        txtNilaiKondisi.setPrefWidth(140);
        aturGayaInput(txtNilaiKondisi);
        aturGayaTombol(btnBeriNilaiKondisi);
        aturGayaTombol(btnRawatMobil);

        FlowPane kondisiRow = new FlowPane(10, 10);
        kondisiRow.getChildren().addAll(
                new Label("Nilai Kondisi:"),
                txtNilaiKondisi,
                btnBeriNilaiKondisi,
                btnRawatMobil
        );
        kondisiRow.setAlignment(Pos.CENTER_LEFT);

        aksiCard.getChildren().addAll(tampilkanRow, bayarRow, kondisiRow);

        VBox outputCard = buatKartu("OUTPUT PROGRAM");
        txtOutput.setEditable(false);
        txtOutput.setWrapText(true);
        txtOutput.setPrefRowCount(7);
        txtOutput.setStyle(
                "-fx-control-inner-background: #F8FAFC;" +
                "-fx-border-color: #E2E8F0;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;"
        );

        aturGayaTombol(btnBersihkanOutput);
        outputCard.getChildren().addAll(txtOutput, btnBersihkanOutput);

        VBox content = new VBox(16, header, infoCard, formCard, aksiCard, outputCard);
        content.setPadding(new Insets(22));
        content.setMaxWidth(1000);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle(
                "-fx-background: #F3F6FA;" +
                "-fx-background-color: #F3F6FA;"
        );

        root.setCenter(scrollPane);
    }

    private VBox buatKartu(String judul) {
        VBox card = new VBox(14);
        card.setPadding(new Insets(18));
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #E2E8F0;" +
                "-fx-border-radius: 14;" +
                "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 10, 0, 0, 3);"
        );

        Label heading = new Label(judul);
        heading.setStyle(
                "-fx-text-fill: #153B50;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );

        card.getChildren().add(heading);
        return card;
    }

    private void tambahBarisInfo(GridPane grid, int baris, String teks, Label value) {
        Label label = new Label(teks);
        label.setStyle(
                "-fx-text-fill: #64748B;" +
                "-fx-font-weight: bold;"
        );
        value.setStyle(
                "-fx-text-fill: #153B50;" +
                "-fx-font-weight: bold;"
        );
        grid.addRow(baris, label, value);
    }

    private void aturGayaInput(Control input) {
        input.setStyle(
                "-fx-background-color: #F8FAFC;" +
                "-fx-border-color: #CBD5E1;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 8;"
        );
    }

    private void aturGayaTombol(Button tombol) {
        tombol.setStyle(
                "-fx-background-color: #EAF2F8;" +
                "-fx-text-fill: #153B50;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 9 14;"
        );
    }

    public Parent getRoot() {
        return root;
    }

    public void tampilkanInformasi(
            String pelanggan,
            String noTelepon,
            String mobilDisewa,
            String totalTagihan,
            String statusBayar) {
        lblPelangganAktif.setText(pelanggan);
        lblNoTeleponAktif.setText(noTelepon);
        lblMobilDisewa.setText(mobilDisewa);
        lblTotalTagihan.setText(totalTagihan);
        lblStatusBayar.setText(statusBayar);
    }

    public void resetFormInput() {
        txtNamaPenyewa.clear();
        txtNoTelepon.clear();
        txtMerkMobil.clear();
        txtPlatMobil.clear();
        txtTarifPerHari.clear();
        txtLamaSewa.clear();
        txtJumlahSolar.clear();
        txtKapasitasBaterai.clear();
    }

    public void setStatus(String pesan) {
        lblStatus.setText(pesan);
    }

    public void appendOutput(String teks) {
        txtOutput.appendText(teks);
    }

    public void clearOutput() {
        txtOutput.clear();
    }

    public void clearUangBayar() {
        txtUangBayar.clear();
    }

    public void clearNilaiKondisi() {
        txtNilaiKondisi.clear();
    }

    public void tampilkanAlert(Alert.AlertType type, String judul, String pesan) {
        Alert alert = new Alert(type);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public ComboBox<String> getCmbJenisMobil() {
        return cmbJenisMobil;
    }

    public TextField getTxtNamaPenyewa() {
        return txtNamaPenyewa;
    }

    public TextField getTxtNoTelepon() {
        return txtNoTelepon;
    }

    public TextField getTxtMerkMobil() {
        return txtMerkMobil;
    }

    public TextField getTxtPlatMobil() {
        return txtPlatMobil;
    }

    public TextField getTxtTarifPerHari() {
        return txtTarifPerHari;
    }

    public TextField getTxtLamaSewa() {
        return txtLamaSewa;
    }

    public TextField getTxtJumlahSolar() {
        return txtJumlahSolar;
    }

    public TextField getTxtKapasitasBaterai() {
        return txtKapasitasBaterai;
    }

    public Button getBtnBuatSewa() {
        return btnBuatSewa;
    }

    public Button getBtnResetForm() {
        return btnResetForm;
    }

    public Button getBtnTampilkanPenyewa() {
        return btnTampilkanPenyewa;
    }

    public Button getBtnTampilkanMobil() {
        return btnTampilkanMobil;
    }

    public Button getBtnTampilkanPembayaran() {
        return btnTampilkanPembayaran;
    }

    public Button getBtnBersihkanOutput() {
        return btnBersihkanOutput;
    }

    public TextField getTxtUangBayar() {
        return txtUangBayar;
    }

    public Button getBtnProsesBayar() {
        return btnProsesBayar;
    }

    public TextField getTxtNilaiKondisi() {
        return txtNilaiKondisi;
    }

    public Button getBtnBeriNilaiKondisi() {
        return btnBeriNilaiKondisi;
    }

    public Button getBtnRawatMobil() {
        return btnRawatMobil;
    }
}