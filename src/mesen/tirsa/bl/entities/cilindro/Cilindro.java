package mesen.tirsa.bl.entities.cilindro;

import mesen.tirsa.bl.entities.circulo.Circulo;
import mesen.tirsa.bl.entities.cuerpo.Cuerpo;
import mesen.tirsa.bl.entities.rectangulo.Rectangulo;

public class Cilindro extends Cuerpo {

    //Atributos
    private Circulo cirInicial;
    private Rectangulo recInicial;

    //Constructores
    public Cilindro(int id, double radio, double largo) {
        super(id);
        cirInicial = new Circulo(id, radio);
        recInicial = new Rectangulo(id, largo, cirInicial.calcularPerimetro());
    }

    //Métodos
        //Getters
    public double getRadio() {
        return cirInicial.getRadio();
    }
    public double getAltura() {
        return recInicial.getLargo();
    }

        //Setters
    public void setRadio(double radio) {
        cirInicial.setRadio(radio);
        recInicial.setAncho(cirInicial.calcularPerimetro());
    }
    public void setAltura(double largo) {
        recInicial.setLargo(largo);
    }

        //Funcionalidades
    public double calcularPerimetro() {
        double p = cirInicial.calcularPerimetro();
        System.out.println("\nEl perímetro del cilindro es de " + p);
        return p;
    }

    public double calcularArea() {
        double a = 2 * Math.PI * getRadio() * (getRadio() + getAltura());
        System.out.println("\nEl área del cilindro es de " + a);
        return a;
    }

    public void imprimirInformacion() {
        System.out.println("\nDatos del cilindro " + getId());
        System.out.println("La altura del cilindro es de " + getAltura());
        System.out.println("El radio del cilindro es de " + getRadio());
        calcularPerimetro();
        calcularArea();
        calcularVolumen();
    }

    public double calcularVolumen() {
        double v = cirInicial.calcularArea() * getAltura();
        System.out.println("\nEl volumen del cilindro es de " + v);
        return v;
    }
}
