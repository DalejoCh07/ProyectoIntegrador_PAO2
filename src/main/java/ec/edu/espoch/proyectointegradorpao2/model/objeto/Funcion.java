package ec.edu.espoch.proyectointegradorpao2.model.objeto;

public class Funcion {
    // Atributos
    private int cantTerminos;
    private double[] constante;
    private double[] exponenteVariable;

    // Constructor
    public Funcion(int cantTerminos) {
        this.cantTerminos = cantTerminos;
        this.constante = new double[cantTerminos];
        this.exponenteVariable = new double[cantTerminos];
    }

    public int getCantTerminos() {
        return cantTerminos;
    }

    public void setCantTerminos(int cantTerminos) {
        this.cantTerminos = cantTerminos;
    }

    public double[] getConstante() {
        return constante;
    }

    public void setConstante(double[] constante) {
        this.constante = constante;
    }

    public double[] getExponenteVariable() {
        return exponenteVariable;
    }

    public void setExponenteVariable(double[] exponenteVariable) {
        this.exponenteVariable = exponenteVariable;
    }
}
