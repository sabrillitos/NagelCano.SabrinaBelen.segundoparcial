package models;

import exceptions.EnergiaInvalidaException;
import exceptions.NumeroSerieInvalido;


public class Industrial extends Robot{
    private double cargaMaxima;

    public Industrial(double cargaMaxima, String nombre, int energia, int numeroSerie) throws NumeroSerieInvalido, EnergiaInvalidaException{
        super(nombre, energia, numeroSerie);
        this.cargaMaxima = cargaMaxima;
    }

    public double getCargaMaxima() {
        return cargaMaxima;
    }

    public void setCargaMaxima(double cargaMaxima) {
        this.cargaMaxima = cargaMaxima;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Industrial{");
        sb.append(super.toString());
        sb.append("cargaMaxima=").append(cargaMaxima);
        sb.append('}');
        return sb.toString();
    }
}
