package ec.edu.espoch.proyectointegradorpao2.controller.interfaces;

import ec.edu.espoch.proyectointegradorpao2.App;
import ec.edu.espoch.proyectointegradorpao2.controller.usecase.ControllerFuncion;
import ec.edu.espoch.proyectointegradorpao2.model.objeto.Funcion;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TrabajoController {

    private ControllerFuncion useCase;
    private Funcion funcion;
    
    @FXML
    private Label lbFuncion;

    @FXML
    private Label lbResTrabajo;

    @FXML
    private TextField tfConstante;

    @FXML
    private TextField tfExponenteVariable;

    @FXML
    private TextField tfTerminos;

    @FXML
    private TextField tfLimiteInf;

    @FXML
    private TextField tfLimiteSup;

    public TrabajoController(){
        this.useCase=new ControllerFuncion();
    }

    @FXML
    private void volverMenu() throws IOException {
        App.setRoot("inicio");
    }
    
    @FXML
    private void handleDefinirGrado() {
        this.funcion = useCase.crearNuevaFuncion(Integer.parseInt(tfTerminos.getText()));
    }

    @FXML
    private void agregarTermino() {
        try {
            useCase.registrarTermino(funcion, Double.parseDouble(tfConstante.getText()), Double.parseDouble(tfExponenteVariable.getText()));
            lbFuncion.setText("F(x) = " + useCase.obtenerVista(funcion));
            tfConstante.clear();
            tfExponenteVariable.clear();
        } catch (Exception e) {
            lbFuncion.setText("Error en datos.");
        }
    }

    @FXML
    private void calcularTrabajo() {
        double a = Double.parseDouble(tfLimiteInf.getText());
        double b = Double.parseDouble(tfLimiteSup.getText());
        lbResTrabajo.setText(useCase.calcularTrabajo(this.funcion, a, b));
    }
}