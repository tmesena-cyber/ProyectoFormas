package mesen.tirsa.bl.entities.cuadrado;

import mesen.tirsa.bl.entities.rectangulo.Rectangulo;

public class Cuadrado extends Rectangulo {

    //Constructores
    public Cuadrado(int id, double lado) {
        super(id, lado, lado);
    }

    //Métodos
        //Setters sobrecargados
    public void setLargo(double lado){
        setLargo(lado);
        setAncho(lado);
        }
    public void setAncho(double lado){
        setLargo(lado);
        setAncho(lado);
    }

        //ToString
    public String toString (){
        return "Cuadrado ID " + getId() + "\nLado: " + getAncho();
    }
        //Funcionalidad
    public double calcularPerimetro() {
        double p = (getAncho() * 2) + (getLargo() * 2);
        System.out.println("\nEl perímetro del cuadrado es de " + p);
        return p;
    }

    public double calcularArea() {
        double a = getAncho() * getLargo();
        System.out.println("\nEl área del cuadrado es de " + a);
        return a;
    }

    public void imprimirInformacion() {
        System.out.println("\nDatos del cuadrado " + getId());
        System.out.println("El lado del cuadrado es de " + getLargo());
        calcularPerimetro();
        calcularArea();
    }

}
