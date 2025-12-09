package controller;

import dao.AkunDAO;
import model.Akun;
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

public class AkunController {
    @FXML private TextField idField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField namaField;
    @FXML private TextField emailField;

    @FXML private TableView<Akun> akunTable;
    @FXML private TableColumn<Akun, Integer> colId;
    @FXML private TableColumn<Akun, String> colUsername;
    @FXML private TableColumn<Akun, String> colNama;
    @FXML private TableColumn<Akun, String> colEmail;

    // variabel
    private AkunDAO akunDAO = new AkunDAO();
    private ObservableList<Akun> akunList = FXCollections.observableArrayList();

    // inisialisasi
    @FXML
    public void initialize() {
        // menghubungkan kolom tabel dengan db model
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        // load data db
        loadData();

        // jika baris diklik, isi form
        akunTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    fillForm(newSelection);
                }
            });
    }

    // method pembantu
    private void loadData() {
        akunList.clear();
        akunList.addAll(akunDAO.getAllAkun());
        akunTable.setItems(akunList);
    }

    private void fillForm(Akun akun) {
        idField.setText(String.valueOf(akun.getId()));
        usernameField.setText(akun.getUsername());
        namaField.setText(akun.getNama());
        emailField.setText(akun.getEmail());
        passwordField.setText(""); //diisi jika pengguna ingin edit saja
    }

    private void clearForm() {
        idField.clear();
        usernameField.clear();
        namaField.clear();
        emailField.clear();
        passwordField.clear();
        akunTable.getSelectionModel().clearSelection();
    }

    // navigasi
    @FXML
    private void handleBack(ActionEvent event) {
        try {
            // Load file FXML Dashboard
            Parent root = FXMLLoader.load(getClass().getResource("/view/DashboardView.fxml"));
            
            // Ambil Stage saat ini dan ganti Scene-nya
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(root);
            
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error Navigasi", "Gagal kembali ke dashboard.");
        }
    }

    // crud
    @FXML
    private void handleAdd() {
        if (usernameField.getText().isEmpty() || passwordField.getText().isEmpty() || namaField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validasi Error", "Username, Password, dan Nama wajib diisi!");
            return;
        }

        // id 0 karena auto increment di db
        Akun akunBaru = new Akun(0, 
                usernameField.getText(), 
                namaField.getText(), 
                emailField.getText());
        
        // simpan ke db lewat dao
        akunDAO.addAkun(akunBaru, passwordField.getText());
        
        loadData();
        clearForm();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Akun berhasil disimpan.");
    }

    @FXML
    private void handleEdit() {
        if (idField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Silakan pilih data dari tabel terlebih dahulu untuk diedit.");
            return;
        }

        Akun akunEdit = new Akun(
                Integer.parseInt(idField.getText()),
                usernameField.getText(),
                namaField.getText(),
                emailField.getText()
        );
        
        // Update ke DB (passwordField dikirim, DAO akan cek kosong/tidak)
        akunDAO.updateAkun(akunEdit, passwordField.getText());
        
        loadData();
        clearForm();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Akun berhasil diperbarui.");
    }

    @FXML
    private void handleDelete() {
        if (idField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Silakan pilih data yang ingin dihapus.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Konfirmasi Hapus");
        confirm.setHeaderText(null);
        confirm.setContentText("Apakah Anda yakin ingin menghapus user: " + usernameField.getText() + "?");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            akunDAO.deleteAkun(Integer.parseInt(idField.getText()));
            loadData();
            clearForm();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data berhasil dihapus.");
        }
    }

    // --- UTILITY ---
    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}