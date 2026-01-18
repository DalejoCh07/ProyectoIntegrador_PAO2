package ec.edu.espoch.proyectointegradorpao2.controller.usecase;

import ec.edu.espoch.proyectointegradorpao2.model.implementacion.Funciones;
import ec.edu.espoch.proyectointegradorpao2.model.interfaz.IFuncion;
import ec.edu.espoch.proyectointegradorpao2.model.objeto.Funcion;

public class ControllerFuncion {
    
    private IFuncion operacion;

    public ControllerFuncion() {
        this.operacion = new Funciones();
    }
    

    public Funcion crearNuevaFuncion(int termino) {
        return new Funcion(termino);
    }

    public void registrarTermino(Funcion funcion, double c, double e) {
        operacion.anadirTermino(funcion, c, e);
    }

    public String obtenerVista(Funcion funcion) {
        return operacion.mostrarFuncion(funcion);
    }

    // Caso de Uso: Cálculo de Fuerza F = -dU/dx
    public String calcularFuerza(Funcion u) {
        if (u == null){
            return "Error: Función no inicializada";
        }
        operacion.derivarFuncion(u);
        return operacion.mostrarFuncion(u);
    }

    // Caso de Uso: Energía Potencial U = -∫ F dx
    public String calcularEnergiaPotencial(Funcion f) {
        if (f == null) {
            return "Error: Función no inicializada";
        }
        return operacion.integrarFuncion(f);
    }

    // Caso de Uso: Trabajo Mecánico W = ∫ F dx (Definida)
    public String calcularTrabajo(Funcion f, double a, double b) {
        if (f == null) {
            return "Error: Función no inicializada";
        }
        return operacion.integrarFuncionDefinida(f, a, b) + " J";
    }
}

