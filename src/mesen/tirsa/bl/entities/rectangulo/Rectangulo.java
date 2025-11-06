package mesen.tirsa.bl.entities.rectangulo;

import mesen.tirsa.bl.entities.figura.Figura;

public class Rectangulo extends Figura {

    //Atributos
    protected double largo;
    protected double ancho;

    //Constructores
    public Rectangulo(int id, double largo, double ancho) {
        super(id);
        this.largo = largo;
        this.ancho = ancho;
    }

    //Métodos
        //Getters
    public double getLargo() {
        return largo;
    }
    public double getAncho() {
        return ancho;
    }

        //Setters
    public void setAncho(double ancho) {
        this.ancho = ancho;
    }
    public void setLargo(double largo) {
        this.largo = largo;
    }

        //ToString
    public String toString (){
        return "Rectángulo ID " + getId() + "\nLargo: " + getLargo() + "\nAncho: " + getAncho();
    }

        //Funcionalidad
    public double calcularPerimetro() {
        double p = (getAncho() * 2) + (getLargo() * 2);
        System.out.println("\nEl perímetro del rectángulo es de " + p);
        return p;
    }

    public double calcularArea() {
        double a = getAncho() * getLargo();
        System.out.println("\nEl área del rectángulo es de " + a);
        return a;
    }

    public void imprimirInformacion() {
        System.out.println("\nDatos del rectángulo " + getId());
        System.out.println("El largo del rectángulo es de " + getLargo());
        System.out.println("El ancho del rectángulo es de " + getAncho());
        calcularPerimetro();
        calcularArea();
    }
}
