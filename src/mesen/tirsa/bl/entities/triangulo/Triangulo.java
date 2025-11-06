package mesen.tirsa.bl.entities.triangulo;

import mesen.tirsa.bl.entities.figura.Figura;

public abstract class Triangulo extends Figura {

    //Atributos
    protected double lado1;
    protected double lado2;
    protected double lado3;

    //Constructores
    public Triangulo(int id, double lado1, double lado2, double lado3) {
        super(id);
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    //Métodos
        //Getters
    public double getLado1() {
        return lado1;
    }
    public double getLado2() {
        return lado2;
    }
    public double getLado3() {
        return lado3;
    }

        //Setters
    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }
    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }
    public void setLado3(double lado3) {
        this.lado3 = lado3;
    }

        //Funcionalidades
    public double calcularPerimetro() {
        double p = lado1 + lado2 + lado3;
        System.out.println("\nEl perímetro del triángulo es de " + p);
        return p;
    }

    public double calcularArea() {
        double sp = calcularPerimetro() / 2;
        double a = Math.sqrt(sp * (sp - lado1) * (sp - lado2) * (sp - lado3));
        System.out.println("\nEl área del triángulo es de " + a);
        return a;
    }

}