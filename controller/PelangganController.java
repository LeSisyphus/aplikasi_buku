package controller;

import dao.PelangganDAO;
import model.Pelanggan;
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

public class PelangganController {

    @FXML private TextField idField;
    @FXML private TextField namaField;
    @FXML private TextField alamatField;
    @FXML private TextField teleponField;

    @FXML private TableView<Pelanggan> pelangganTable;
    @FXML private TableColumn<Pelanggan, Integer> colId;
    @FXML private TableColumn<Pelanggan, String> colNama;
    @FXML private TableColumn<Pelanggan, String> colAlamat;
    @FXML private TableColumn<Pelanggan, String> colTelepon;

    private PelangganDAO pelangganDAO = new PelangganDAO();
    private ObservableList<Pelanggan> pelangganList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colAlamat.setCellValueFactory(new PropertyValueFactory<>("alamat"));
        colTelepon.setCellValueFactory(new PropertyValueFactory<>("telepon"));

        loadData();

        pelangganTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    fillForm(newSelection);
                }
            });
    }

    private void loadData() {
        pelangganList.clear();
        pelangganList.addAll(pelangganDAO.getAllPelanggan());
        pelangganTable.setItems(pelangganList);
    }

    private void fillForm(Pelanggan p) {
        idField.setText(String.valueOf(p.getId()));
        namaField.setText(p.getNama());
        alamatField.setText(p.getAlamat());
        teleponField.setText(p.getTelepon());
    }

    private void clearForm() {
        idField.clear();
        namaField.clear();
        alamatField.clear();
        teleponField.clear();
        pelangganTable.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/DashboardView.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Gagal kembali ke dashboard.");
        }
    }

    @FXML
    private void handleAdd() {
        if (namaField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validasi", "Nama Pelanggan wajib diisi!");
            return;
        }

        Pelanggan pBaru = new Pelanggan(0, 
                namaField.getText(), 
                alamatField.getText(), 
                teleponField.getText());
        
        pelangganDAO.addPelanggan(pBaru);
        
        loadData();
        clearForm();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Pelanggan berhasil ditambahkan.");
    }

    @FXML
    private void handleEdit() {
        if (idField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data pelanggan yang akan diedit.");
            return;
        }

        Pelanggan pEdit = new Pelanggan(
                Integer.parseInt(idField.getText()),
                namaField.getText(),
                alamatField.getText(),
                teleponField.getText()
        );
        
        pelangganDAO.updatePelanggan(pEdit);
        
        loadData();
        clearForm();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Pelanggan berhasil diperbarui.");
    }

    @FXML
    private void handleDelete() {
        if (idField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data pelanggan yang ingin dihapus.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Konfirmasi Hapus");
        confirm.setHeaderText(null);
        confirm.setContentText("Yakin ingin menghapus pelanggan: " + namaField.getText() + "?");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            pelangganDAO.deletePelanggan(Integer.parseInt(idField.getText()));
            loadData();
            clearForm();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Pelanggan berhasil dihapus.");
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