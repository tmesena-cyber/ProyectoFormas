package mesen.tirsa.bl.entities.tetraedro;

import mesen.tirsa.bl.entities.cuerpo.Cuerpo;
import mesen.tirsa.bl.entities.equilatero.Equilatero;

public class Tetraedro extends Cuerpo {

    //Atributos
    private Equilatero trianInicialM;

    //Constructores
    public Tetraedro(int id, double lado) {
        super(id);
        trianInicialM = new Equilatero(id, lado);
    }

    //Métodos
        //Getters
    public double getArista() {
        return trianInicialM.getLado1();
    }

        //Setters
    public void setArista(double lado) {
        trianInicialM.setLado1(lado);
    }

        //Funcionalidad
    public double calcularVolumen() {
        double v = (Math.pow(getArista(),3)*Math.sqrt(2) / 12);
        System.out.println("\nEl volumen del tetraedro es de " + v);
        return v;
    }

    public double calcularPerimetro() {
        double p = getArista() * 6;
        System.out.println("\nEl perímetro del tetraedro es de " + p);
        return p;
    }

    public double calcularArea() {
        double a = trianInicialM.calcularArea() * 4;
        System.out.println("El área del tetraedro es de " + a);
        return a;
    }

    public void imprimirInformacion() {
        System.out.println("\nDatos del tetraedro " + getId());
        System.out.println("El arista del tetraedro es de " + getArista());
        calcularPerimetro();
        calcularArea();
        calcularVolumen();
    }
}
