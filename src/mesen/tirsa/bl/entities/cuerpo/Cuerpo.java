package mesen.tirsa.bl.entities.cuerpo;

import mesen.tirsa.bl.entities.forma.Forma;

public abstract class Cuerpo implements Forma {

    //Atributos
    protected final int  id;

    //Constructor
    public Cuerpo(int id) {
        this.id = id;
    }

    //Métodos
        //Getters
    public int getId() {
        return id;
    }

        //Equals
    public boolean equals(Cuerpo cuerpo){
        return id == cuerpo.getId();
    }
        //Funcionalidad
    public abstract double calcularVolumen();
}
