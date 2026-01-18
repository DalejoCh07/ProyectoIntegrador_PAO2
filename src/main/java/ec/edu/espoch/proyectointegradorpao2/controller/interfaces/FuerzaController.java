package ec.edu.espoch.proyectointegradorpao2.controller.interfaces;

import ec.edu.espoch.proyectointegradorpao2.App;
import ec.edu.espoch.proyectointegradorpao2.controller.usecase.ControllerFuncion;
import ec.edu.espoch.proyectointegradorpao2.model.objeto.Funcion;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class FuerzaController {

    private ControllerFuncion useCase;
    private Funcion funcion;
    
    @FXML
    private TextField tfTerminos;
    @FXML
    private Label lbFuncion;
    @FXML
    private Label lbResFuerza;
    @FXML
    private TextField tfConstante;
    @FXML
    private TextField tfExponenteVariable;

    public FuerzaController(){
        this.useCase=new ControllerFuncion();
    }

    @FXML
    private void volverMenu() throws IOException {
        App.setRoot("inicio");
    }
    
    @FXML
    private void handleDefinirGrado() {
        try {
            this.funcion = useCase.crearNuevaFuncion(Integer.parseInt(tfTerminos.getText()));
        } catch (NumberFormatException e) {
            lbFuncion.setText("Error: Grado inválido.");
        }
    }

    @FXML
    private void agregarTermino() {
        try {
            useCase.registrarTermino(funcion, Double.parseDouble(tfConstante.getText()), Double.parseDouble(tfExponenteVariable.getText()));
            lbFuncion.setText("U(x) = " + useCase.obtenerVista(funcion));
            tfConstante.clear();
            tfExponenteVariable.clear();
        } catch (Exception e) {
            lbFuncion.setText("Error en datos.");
        }
    }

    @FXML
    private void calcularFuerza() {
        // El controlador solo muestra el resultado procesado por el caso de uso
        lbResFuerza.setText(useCase.calcularFuerza(this.funcion));
    }
}
