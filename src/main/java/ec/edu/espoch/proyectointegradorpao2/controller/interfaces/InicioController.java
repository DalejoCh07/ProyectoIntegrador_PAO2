package ec.edu.espoch.proyectointegradorpao2.controller.interfaces;

import ec.edu.espoch.proyectointegradorpao2.App;
import java.io.IOException;
import javafx.fxml.FXML;

public class InicioController {

    @FXML
    private void fuerza() throws IOException {
        App.setRoot("fuerza");
    }

    @FXML
    private void energia() throws IOException {
        App.setRoot("energiaPotencial");
    }

    @FXML
    private void trabajo() throws IOException {
        App.setRoot("trabajo");
    }

    // Nuevo método para acceder a las herramientas de administrador
    @FXML
    private void adminTools() throws IOException {
        App.setRoot("herramientasAdministrador");
    }
}
