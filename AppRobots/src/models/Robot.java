package models;

import exceptions.EnergiaInvalidaException;
import exceptions.NumeroSerieInvalido;

public abstract class Robot {
    protected String nombre;
    protected int energia;
    protected int numeroSerie;

    public Robot(String nombre, int energia, int numeroSerie) throws NumeroSerieInvalido, EnergiaInvalidaException {
        if(numeroSerie < 0){
            throw new NumeroSerieInvalido("El numero de serie debe ser positivo");
        }
        if (energia < 0 || energia > 100){
            throw new EnergiaInvalidaException("La energia debe estar entre 0 y 100");
        }
        this.nombre = nombre;
        this.energia = energia;
        this.numeroSerie = numeroSerie;
    }
    
    public Robot(){
        
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getEnergia() {
        return this.energia;
    }

    public int getNumeroSerie() {
        return this.numeroSerie;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEnergia(int energia) throws EnergiaInvalidaException {
        if (energia < 0 || energia > 100){
            throw new EnergiaInvalidaException("La energia debe estar entre 0 y 100");
        } 
        this.energia = energia;

    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Robot other = (Robot) obj;
        return this.numeroSerie == other.numeroSerie;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Robot{");
        sb.append("nombre=").append(nombre);
        sb.append(", energia=").append(energia);
        sb.append(", numeroSerie=").append(numeroSerie);
        sb.append('}');
        return sb.toString();
    }

}


