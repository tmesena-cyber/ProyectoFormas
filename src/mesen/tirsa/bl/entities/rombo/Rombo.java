package mesen.tirsa.bl.entities.rombo;

import mesen.tirsa.bl.entities.figura.Figura;

public class Rombo extends Figura {

    //Atributos
    private double dMayor;
    private double dMenor;

    //Constructores
    public Rombo(int id, double dMayor, double dMenor) {
        super(id);
        this.dMayor = dMayor;
        this.dMenor = dMenor;
    }

    //Métodos
        //Getters
    public double getDiagonalMayor() {
        return dMayor;
    }
    public double getDiagonalMenor() {
        return dMenor;
    }

        //Setters
    public void setDiagonalMayor(double dMayor) {
        this.dMayor = dMayor;
    }
    public void setDiagonalMenor(double dMenor) {
        this.dMenor = dMenor;
    }

        //ToString
    public String toString(){
        return "Rombo ID " + getId() + "\nDiagonal Mayor: " + getDiagonalMayor() + "\nDiagonal menor: " + getDiagonalMenor();
    }

        //Funcionalidad
    public double calcularPerimetro() {
        double p = 2 * Math.sqrt((Math.pow(getDiagonalMayor(), 2) + Math.pow(getDiagonalMenor(), 2)));
        System.out.println("\nEl perímetro del rombo es de " + p);
        return p;
    }

    public double calcularArea() {
        double a = (getDiagonalMayor() * getDiagonalMenor()) / 2;
        System.out.println("\nEl área del rombo es de " + a);
        return a;
    }

    public void imprimirInformacion() {
        System.out.println("\nDatos del rombo " + getId());
        System.out.println("La diagonal mayor es de " + getDiagonalMayor());
        System.out.println("La diagonal menor es de " + getDiagonalMenor());
        calcularPerimetro();
        calcularArea();
    }
}
