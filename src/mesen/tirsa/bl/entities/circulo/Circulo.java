package mesen.tirsa.bl.entities.circulo;

import mesen.tirsa.bl.entities.figura.Figura;

public class Circulo extends Figura {

    //Atributos
    private double radio;

    //Contructores
    public Circulo(int id, double radio) {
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

        //ToString
    public String toString(){
        return "\nCírculo ID " + getId() + "\nRadio: " + getRadio();
    }

        //Funcionalidad
    public double calcularDiametro(){
        double d = getRadio() * 2;
        System.out.println("\nEl diámetro del círculo es de " + d);
        return d;
    }

    public double calcularPerimetro() {
        double p = (getRadio() * 2) * Math.PI;
        System.out.println("\nEl perímetro del círculo es de " + p);
        return p;
    }

    public double calcularArea() {
        double a = (Math.pow(getRadio(), 2)) * Math.PI;
        System.out.println("\nEl área del círculo es de " + a);
        return a;
    }

    public void imprimirInformacion() {
        System.out.println("\nDatos del círculo " + getId());
        System.out.println("El radio del círculo es de " + getRadio());
        calcularPerimetro();
        calcularArea();
    }
}
