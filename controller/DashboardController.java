package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DashboardController {

    @FXML
    private void handleMenuAkun(ActionEvent event) {
        changeScene(event, "/view/AkunView.fxml");
    }

    @FXML
    private void handleMenuPelanggan(ActionEvent event) {
        changeScene(event, "/view/PelangganView.fxml");
    }

    @FXML
    private void handleMenuBarang(ActionEvent event) {
        changeScene(event, "/view/BarangView.fxml");
    }

    @FXML
    private void handleMenuTransaksi(ActionEvent event) {
        changeScene(event, "/view/TransaksiView.fxml");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        changeScene(event, "/view/LoginView.fxml");
    }

    private void changeScene(ActionEvent event, String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            
            Scene currentScene = stage.getScene();
            currentScene.setRoot(root);
            
            
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Gagal memuat halaman: " + fxmlPath);
        }
    }
}