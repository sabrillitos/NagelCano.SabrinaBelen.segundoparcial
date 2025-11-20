package models;

import exceptions.EnergiaInvalidaException;
import exceptions.NumeroSerieInvalido;


public class Domestico extends Robot {
    private int cantidadTareas;

    public Domestico(int cantidadTareas, String nombre, int energia, int numeroSerie) throws NumeroSerieInvalido, EnergiaInvalidaException {
        super(nombre, energia, numeroSerie);
        this.cantidadTareas = cantidadTareas;
    }

    public int getCantidadTareas() {
        return cantidadTareas;
    }

    public void setCantidadTareas(int cantidadTareas) {
        this.cantidadTareas = cantidadTareas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Domestico{");
        sb.append(super.toString());
        sb.append("cantidadTareas=").append(cantidadTareas);
        sb.append('}');
        return sb.toString();
    }

    
    
}
