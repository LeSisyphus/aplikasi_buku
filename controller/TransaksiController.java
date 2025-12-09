package controller;

import dao.TransaksiDAO;
import model.Transaksi;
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

public class TransaksiController {

    @FXML private TextField idField;
    @FXML private TextField tanggalField;
    @FXML private TextField totalField;
    @FXML private TextField pelangganIdField;
    @FXML private TableView<Transaksi> transaksiTable;
    @FXML private TableColumn<Transaksi, Integer> colId;
    @FXML private TableColumn<Transaksi, String> colTanggal;
    @FXML private TableColumn<Transaksi, String> colNamaPelanggan;
    @FXML private TableColumn<Transaksi, Double> colTotal;

    private TransaksiDAO transaksiDAO = new TransaksiDAO();
    private ObservableList<Transaksi> transaksiList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colNamaPelanggan.setCellValueFactory(new PropertyValueFactory<>("namaPelanggan"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalBayar"));


        loadDataTransaksi();

        transaksiTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    fillForm(newSelection);
                }
            });
    }

    private void loadDataTransaksi() {
        transaksiList.clear();
        transaksiList.addAll(transaksiDAO.getAllTransaksi());
        transaksiTable.setItems(transaksiList);
    }

    private void fillForm(Transaksi t) {
        idField.setText(String.valueOf(t.getId()));
        tanggalField.setText(t.getTanggal());
        totalField.setText(String.valueOf(t.getTotalBayar()));
        pelangganIdField.setText(String.valueOf(t.getPelangganId()));
    }

    private void clearForm() {
        idField.clear();
        tanggalField.clear();
        totalField.clear();
        pelangganIdField.clear(); 
        transaksiTable.getSelectionModel().clearSelection();
    }
    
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

    @FXML
    private void handleAdd() {
        if (tanggalField.getText().isEmpty() || pelangganIdField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Tanggal dan ID Pelanggan wajib diisi!");
            return;
        }

        try {
            String tanggal = tanggalField.getText();
            double total = Double.parseDouble(totalField.getText());
            
            // Ambil ID Pelanggan dari TextField (Input Manual)
            int pelangganId = Integer.parseInt(pelangganIdField.getText());

            // Simpan Transaksi
            Transaksi tBaru = new Transaksi(0, tanggal, pelangganId, "", total);
            transaksiDAO.addTransaksi(tBaru);
            
            loadDataTransaksi();
            clearForm();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Transaksi berhasil disimpan.");

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error Format", "Total Bayar dan ID Pelanggan harus berupa angka!");
        } catch (Exception e) {
            // Menangkap error jika ID Pelanggan tidak ada di database (Foreign Key Error)
            showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal simpan. Pastikan ID Pelanggan ada di database!");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleEdit() {
        if (idField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih transaksi yang ingin diedit.");
            return;
        }
        
        try {
            int id = Integer.parseInt(idField.getText());
            String tanggal = tanggalField.getText();
            double total = Double.parseDouble(totalField.getText());
            int pelangganId = Integer.parseInt(pelangganIdField.getText());

            Transaksi tEdit = new Transaksi(id, tanggal, pelangganId, "", total);
            transaksiDAO.updateTransaksi(tEdit);

            loadDataTransaksi();
            clearForm();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Transaksi berhasil diperbarui.");

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error Format", "Total Bayar dan ID Pelanggan harus berupa angka!");
        } catch (Exception e) {
             showAlert(Alert.AlertType.ERROR, "Error Database", "Gagal update. Pastikan ID Pelanggan valid!");
        }
    }

    @FXML
    private void handleDelete() {
        if (idField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih transaksi yang ingin dihapus.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Konfirmasi Hapus");
        confirm.setHeaderText(null);
        confirm.setContentText("Yakin ingin menghapus transaksi ID " + idField.getText() + "?");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            transaksiDAO.deleteTransaksi(Integer.parseInt(idField.getText()));
            loadDataTransaksi();
            clearForm();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Transaksi berhasil dihapus.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}