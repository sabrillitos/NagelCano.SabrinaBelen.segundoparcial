package models;

import exceptions.NumeroSerieExistenteException;
import java.util.ArrayList;
import java.util.List;


public class Laboratorio {

    private List<Robot> robots = new ArrayList<>();

    public Laboratorio(List<Robot> listaCargada) {
        this.robots.addAll(listaCargada);
    }
    
    public void agregarRobot(Robot r) throws NumeroSerieExistenteException {
        if (this.robots.contains(r)) {
            throw new NumeroSerieExistenteException("El número de serie " + r.getNumeroSerie() + " ya está registrado.");
        }
        this.robots.add(r);
    }
    
    public void eliminarRobot(Robot r) {
        this.robots.remove(r);
    }
    
    public ArrayList<Robot> getRobots(){
        return new ArrayList<>(this.robots);
    }
}
