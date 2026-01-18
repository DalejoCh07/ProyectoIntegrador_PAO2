package ec.edu.espoch.proyectointegradorpao2.controller.interfaces;

import ec.edu.espoch.proyectointegradorpao2.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class HerramientasAdministradorController {

    @FXML 
    private PasswordField pfAccessCode;
    
    @FXML 
    private VBox loginSection;
    
    @FXML 
    private VBox toolsSection;
    
    @FXML 
    private Label lblLoginStatus;
    
    @FXML 
    private Label lblAdminActionStatus;

    // Código de acceso definido para el grupo
    private final String SECRET_CODE = "ESPOCH2026"; 

    @FXML
    private void handleVerifyCode() {
        if (pfAccessCode.getText().equals(SECRET_CODE)) {
            // Desbloquea la sección administrativa
            loginSection.setVisible(false);
            loginSection.setManaged(false);
            toolsSection.setVisible(true);
            toolsSection.setManaged(true);
            lblLoginStatus.setText("");
        } else {
            lblLoginStatus.setText("Acceso Denegado: Código Incorrecto.");
            pfAccessCode.clear();
        }
    }

    @FXML
    private void handleSystemStatus() {
        // Relación con Administración de SO: Uso de Memoria
        long totalMemory = Runtime.getRuntime().totalMemory() / 1024 / 1024;
        long freeMemory = Runtime.getRuntime().freeMemory() / 1024 / 1024;
        lblAdminActionStatus.setText("RAM en uso: " + (totalMemory - freeMemory) + "MB / " + totalMemory + "MB.");
    }

    @FXML
    private void handleClearHistory() {
        // Lógica para limpiar el registro de operaciones 
        lblAdminActionStatus.setText("Historial de cálculos eliminado.");
    }

    @FXML
    private void handleExportLogs() {
        // Simulación de exportación de datos
        lblAdminActionStatus.setText("Archivo generado: reporte_sistema.csv");
    }

    @FXML
    private void handleResetApp() {
        lblAdminActionStatus.setText("Variables del sistema reiniciadas.");
    }

    @FXML
    private void volverMenu() throws IOException {
        App.setRoot("inicio");
    }
}
