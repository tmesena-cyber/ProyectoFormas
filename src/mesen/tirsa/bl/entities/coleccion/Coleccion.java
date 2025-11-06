package mesen.tirsa.bl.entities.coleccion;

import mesen.tirsa.bl.entities.cuerpo.Cuerpo;
import mesen.tirsa.bl.entities.figura.Figura;

import java.util.ArrayList;

public class Coleccion {
    private ArrayList<Figura> figuras;
    private ArrayList<Cuerpo> cuerpos;

    //Métodos

    public void agregarCuerpo(Cuerpo cuerpo) {
        cuerpos.add(cuerpo);
    }

    public void agregarFigura(Figura figura) {
        figuras.add(figura);
    }
}
