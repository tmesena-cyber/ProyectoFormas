package mesen.tirsa.bl.entities.escaleno;

import mesen.tirsa.bl.entities.triangulo.Triangulo;

public class Escaleno extends Triangulo {

    //Constructores
    public Escaleno(int id, double lado1, double lado2, double lado3) {
        super(id, lado1, lado2, lado3);
    }

    //Métodos
        //To String
    public String toString(){
        return "Triángulo escaleno ID " + getId() + "\nLado 1: " + getLado1() + "\nLado 2: " + getLado2() + "\nLado 3: " + getLado3();
    }

        //Funcionalidad
    public void imprimirInformacion() {
        System.out.println("\nDatos del triángulo escaleno " + getId());
        System.out.println("El lado 1 del triángulo escaleno es de " + getLado1());
        System.out.println("El lado 2 del triángulo escaleno es de " + getLado2());
        System.out.println("El lado 3 del triángulo escaleno es de " + getLado3());
        calcularPerimetro();
        calcularArea();
    }
}
