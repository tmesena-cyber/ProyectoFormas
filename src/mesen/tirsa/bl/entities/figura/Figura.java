package mesen.tirsa.bl.entities.figura;

import mesen.tirsa.bl.entities.forma.Forma;

public abstract class Figura implements Forma {

    //Atributos
    protected final int  id;

    //Constructor
    public Figura(int id) {
        this.id = id;
    }

    //Getters
    public int getId() {
        return id;
    }

    //Equals
    public boolean equals(Figura figura){
        return id == figura.getId();
    }
}
