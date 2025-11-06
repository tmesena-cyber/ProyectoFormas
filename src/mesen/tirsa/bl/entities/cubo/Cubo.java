package mesen.tirsa.bl.entities.cubo;

import mesen.tirsa.bl.entities.cuerpo.Cuerpo;
import mesen.tirsa.bl.entities.cuadrado.Cuadrado;

public class Cubo extends Cuerpo {

    //Atributos
    private Cuadrado cuadradoInicial;

    //Constructores
    public Cubo(int id, double lado) {
        super(id);
        cuadradoInicial = new Cuadrado(id, lado);
    }

    //Métodos
        //Getters
    public double getLadoCuadrado() {
        return cuadradoInicial.getAncho();
    }

        //Setters
    public void setCuadradoInicial(double lado) {
        cuadradoInicial.setAncho(lado);
    }

    //Funcionalidades
    public double calcularPerimetro() {
        double p = cuadradoInicial.calcularPerimetro() * 12;
        System.out.println("\nEl perímetro del cubo es de " + p);
        return p;
    }

    public double calcularArea() {
        double a = cuadradoInicial.calcularArea() * 6;
        System.out.println("\nEl perímetro del cubo es de " + a);
        return a;
    }

    public void imprimirInformacion() {
        System.out.println("\nDatos del cubo " + getId());
        System.out.println("La arista del cubo es de " + cuadradoInicial.getLargo());
        calcularPerimetro();
        calcularArea();
        calcularVolumen();
    }

    public double calcularVolumen() {
        double v = Math.pow(cuadradoInicial.getAncho(),3);
        System.out.println("\nEl volumen del cubo es de " + v);
        return v;
    }
}
