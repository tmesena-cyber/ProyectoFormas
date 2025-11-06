package mesen.tirsa.bl.entities.equilatero;

import mesen.tirsa.bl.entities.triangulo.Triangulo;

public class Equilatero extends Triangulo {

    //Constructores
    public Equilatero(int id, double lado) {
        super(id, lado, lado, lado);
    }

    //Métodos
        //Setters
    public void setLado1(double lado){
        lado1 = lado;
        lado2 = lado;
        lado3 = lado;
    }
    public void setLado2(double lado){
        lado1 = lado;
        lado2 = lado;
        lado3 = lado;
    }
    public void setLado3(double lado){
        lado1 = lado;
        lado2 = lado;
        lado3 = lado;
    }

        //To String
    public String toString(){
        return "Triángulo equilátero ID " + getId() + "\nLado 1: " + getLado1() + "\nLado 2: " + getLado2() + "\nLado 3: " + getLado3();
    }

        //Funcionalidad
    public void imprimirInformacion() {
        System.out.println("\nDatos del triángulo equilátero " + getId());
        System.out.println("El lado 1 del triángulo equilátero es de " + getLado1());
        System.out.println("El lado 2 del triángulo equilátero es de " + getLado2());
        System.out.println("El lado 3 del triángulo equilátero es de " + getLado3());
        calcularPerimetro();
        calcularArea();
    }
}
