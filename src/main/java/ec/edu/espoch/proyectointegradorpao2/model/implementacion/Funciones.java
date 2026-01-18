package ec.edu.espoch.proyectointegradorpao2.model.implementacion;

import ec.edu.espoch.proyectointegradorpao2.model.interfaz.IFuncion;
import ec.edu.espoch.proyectointegradorpao2.model.objeto.Funcion;

public class Funciones implements IFuncion {
    
    @Override
    public void anadirTermino(Funcion funcion, double newConstante, double newExponenteVariable) {
        for (int i = 0; i < funcion.getCantTerminos(); i++) {
            // Buscamos un espacio vacío (donde ambos sean 0)
            if (funcion.getConstante()[i] == 0 && funcion.getExponenteVariable()[i] == 0) {
                funcion.getConstante()[i] = newConstante;
                funcion.getExponenteVariable()[i] = newExponenteVariable;
                break;
            }
        }
    }

    @Override
    public String mostrarFuncion(Funcion funcion) {
        String impFuncion = "";
        // Corregido el error de sintaxis del for y la concatenación
        for (int i = 0; i < funcion.getCantTerminos(); i++) {
            if (funcion.getConstante()[i] != 0) { // Solo mostrar si hay un valor
                String cons = String.valueOf(funcion.getConstante()[i]);
                String exVar = String.valueOf(funcion.getExponenteVariable()[i]);
                
                // Concatenamos (+=) para no borrar el término anterior
                if (funcion.getConstante()[i]>=0){
                    impFuncion += "+"+cons + "x^" + exVar; 
                } else{
                    impFuncion += cons + "x^" + exVar;
                }
            }
        }
        return impFuncion;
    }

    public void derivarFuncion(Funcion funcion){
        for (int i = 0; i < funcion.getCantTerminos(); i++) {
            funcion.getConstante()[i]*=funcion.getExponenteVariable()[i];
            funcion.getExponenteVariable()[i]--;
        }
        for (int i = 0; i < funcion.getCantTerminos(); i++) {
                funcion.getConstante()[i] *= -1;
            }
    }
    
    @Override
    public String integrarFuncion(Funcion funcion){
        double[] auxConstante= new double[funcion.getCantTerminos()];
        for (int i = 0; i < funcion.getCantTerminos(); i++) {
            funcion.getExponenteVariable()[i]++;
            funcion.getConstante()[i] *= -1;
        }
       
        String impFuncion = "";
        // Corregido el error de sintaxis del for y la concatenación
        for (int i = 0; i < funcion.getCantTerminos(); i++) {
            if (funcion.getConstante()[i] != 0) { // Solo mostrar si hay un valor
                String cons = String.valueOf(funcion.getConstante()[i]);
                String exVar = String.valueOf(funcion.getExponenteVariable()[i]);
                
                // Concatenamos (+=) para no borrar el término anterior
                if (funcion.getConstante()[i]>=0){
                    impFuncion += "+"+ cons + "x^" + exVar + "/" + exVar; 
                } else{
                    impFuncion += cons + "x^" + exVar + "/" + exVar;
                }
            }
        }
        return impFuncion + "+C";
    }
    
    @Override
    public String integrarFuncionDefinida(Funcion funcion, double limiteInf, double limiteSup){
        double auxLimiteInf=0;
        double auxLimiteSup=0;
        double resLimiteInf=0;
        double resLimiteSup=0;
        double resIntegral=0;
        for (int i = 0; i < funcion.getCantTerminos(); i++) {
            funcion.getExponenteVariable()[i]++;
            auxLimiteInf=(funcion.getConstante()[i]*Math.pow(limiteInf, funcion.getExponenteVariable()[i]))/funcion.getExponenteVariable()[i];
            resLimiteInf+=auxLimiteInf;
            auxLimiteSup=(funcion.getConstante()[i]*Math.pow(limiteSup, funcion.getExponenteVariable()[i]))/funcion.getExponenteVariable()[i];
            resLimiteSup+=auxLimiteSup;
        }
        resIntegral=resLimiteSup-resLimiteInf;
        String impFuncion=String.valueOf(resIntegral);
        return impFuncion;
    }
}
