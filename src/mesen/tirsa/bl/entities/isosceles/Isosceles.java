package mesen.tirsa.bl.entities.isosceles;

import mesen.tirsa.bl.entities.triangulo.Triangulo;

public class Isosceles extends Triangulo {

    //Constructores
    public Isosceles(int id, double lado1, double lado2) {
        super(id, lado1, lado2, lado2);
    }

    //Métodos
        //Setters
    public void setLado2(double lado){
        lado2 = lado;
        lado3 = lado;
    }
    public void setLado3(double lado){
        lado2 = lado;
        lado3 = lado;
    }

        //To String
    public String toString(){
        return "Triángulo isosceles ID " + getId() + "\nLado 1: " + getLado1() + "\nLado 2: " + getLado2() + "\nLado 3: " + getLado3();
    }

        //Funcionalidad
    public void imprimirInformacion() {
        System.out.println("\nDatos del triángulo isosceles " + getId());
        System.out.println("El lado 1 del triángulo isosceles es de " + getLado1());
        System.out.println("El lado 2 del triángulo isosceles es de " + getLado2());
        System.out.println("El lado 3 del triángulo isosceles es de " + getLado3());
        calcularPerimetro();
        calcularArea();
    }
}
