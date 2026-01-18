
package ec.edu.espoch.proyectointegradorpao2.model.interfaz;

import ec.edu.espoch.proyectointegradorpao2.model.objeto.Funcion;


public interface IFuncion {
    // Metodos
    public void anadirTermino(Funcion funcion, double newConstante, double newExponenteVariable);

    public String mostrarFuncion(Funcion funcion);
    
    public void derivarFuncion(Funcion funcion);
    
    public String integrarFuncion(Funcion funcion);
    
    public String integrarFuncionDefinida(Funcion funcion, double limiteInf, double limiteSup);
}

