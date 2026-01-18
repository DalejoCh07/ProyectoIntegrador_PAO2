module ec.edu.espoch.proyectointegradorpao2 {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.proyectointegradorpao2.controller.interfaces to javafx.fxml;
    exports ec.edu.espoch.proyectointegradorpao2;
}
