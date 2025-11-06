package mesen.tirsa.bl.entities.esfera;

import mesen.tirsa.bl.entities.cuerpo.Cuerpo;

public class Esfera extends Cuerpo {

    //Atributos
    private double radio;

    //Constructores
    public Esfera(int id, double radio) {
        super(id);
        this.radio = radio;
    }

    //Métodos
        //Getters
    public double getRadio() {
        return radio;
    }

        //Setters
    public void setRadio(double radio) {
        this.radio = radio;
    }

        //Funcionalidad
    public double calcularVolumen() {
        double v = (4/3) * Math.PI * Math.pow(getRadio(),3);
        System.out.println("\nEl volumen de la esfera es de " + v);
        return v;
    }

    public double calcularPerimetro() {
        double c = 2 * Math.PI * getRadio();
        System.out.println("\nLa circunferencia de la esfera es de " + c);
        return c;
    }

    public double calcularArea() {
        double a = 4 * Math.PI * Math.pow(getRadio(), 2);
        System.out.println("\nEl área de la esfera es de " + a);
        return a;
    }

    public void imprimirInformacion() {
        System.out.println("\nDatos de la esfera " + getId());
        System.out.println("El radio de la esfera es de " + getRadio());
        calcularPerimetro();
        calcularArea();
        calcularVolumen();
    }
}
