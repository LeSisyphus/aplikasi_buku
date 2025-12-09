package controller;

import dao.BarangDAO;
import model.Barang;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class BarangController {

    // --- FXML FIELDS ---
    @FXML private TextField idField;
    @FXML private TextField namaBarangField;
    @FXML private TextField hargaField;
    @FXML private TextField stokField;

    @FXML private TableView<Barang> barangTable;
    @FXML private TableColumn<Barang, Integer> colId;
    @FXML private TableColumn<Barang, String> colNamaBarang;
    @FXML private TableColumn<Barang, Double> colHarga;
    @FXML private TableColumn<Barang, Integer> colStok;

    // variabel
    private BarangDAO barangDAO = new BarangDAO();
    private ObservableList<Barang> barangList = FXCollections.observableArrayList();

    // inisialisasi
    @FXML
    public void initialize() {
        // Setup Kolom
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNamaBarang.setCellValueFactory(new PropertyValueFactory<>("namaBarang"));
        colHarga.setCellValueFactory(new PropertyValueFactory<>("hargaSatuan"));
        colStok.setCellValueFactory(new PropertyValueFactory<>("stok"));

        // load data
        loadData();

        // listener table
        barangTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    fillForm(newSelection);
                }
            });
    }

    // method pembantu
    private void loadData() {
        barangList.clear();
        barangList.addAll(barangDAO.getAllBarang());
        barangTable.setItems(barangList);
    }

    private void fillForm(Barang b) {
        idField.setText(String.valueOf(b.getId()));
        namaBarangField.setText(b.getNamaBarang());
        // Konversi angka ke string agar bisa masuk TextField
        hargaField.setText(String.valueOf(b.getHargaSatuan()));
        stokField.setText(String.valueOf(b.getStok()));
    }

    private void clearForm() {
        idField.clear();
        namaBarangField.clear();
        hargaField.clear();
        stokField.clear();
        barangTable.getSelectionModel().clearSelection();
    }

    // navigasi
    @FXML
    private void handleBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/DashboardView.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // crud
    @FXML
    private void handleAdd() {
        if (namaBarangField.getText().isEmpty() || hargaField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Nama Barang dan Harga wajib diisi!");
            return;
        }

        try {
            // Konversi String ke Angka
            String nama = namaBarangField.getText();
            double harga = Double.parseDouble(hargaField.getText());
            int stok = stokField.getText().isEmpty() ? 0 : Integer.parseInt(stokField.getText());

            Barang barangBaru = new Barang(0, nama, harga, stok);
            barangDAO.addBarang(barangBaru);
            
            loadData();
            clearForm();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Barang berhasil ditambahkan.");

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error Format", "Harga dan Stok harus berupa angka!");
        }
    }

    @FXML
    private void handleEdit() {
        if (idField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih barang yang akan diedit.");
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            String nama = namaBarangField.getText();
            double harga = Double.parseDouble(hargaField.getText());
            int stok = Integer.parseInt(stokField.getText());

            Barang barangEdit = new Barang(id, nama, harga, stok);
            barangDAO.updateBarang(barangEdit);

            loadData();
            clearForm();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Barang berhasil diupdate.");

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error Format", "Harga dan Stok harus berupa angka!");
        }
    }

    @FXML
    private void handleDelete() {
        if (idField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih barang yang akan dihapus.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Konfirmasi Hapus");
        confirm.setHeaderText(null);
        confirm.setContentText("Yakin ingin menghapus barang: " + namaBarangField.getText() + "?");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            barangDAO.deleteBarang(Integer.parseInt(idField.getText()));
            loadData();
            clearForm();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Barang berhasil dihapus.");
        }
    }

    // alert
    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}