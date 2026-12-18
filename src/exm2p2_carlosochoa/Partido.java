/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exm2p2_carlosochoa;

/**
 *
 * @author Carlos Antonio
 */
public class Partido {

    private Equipo local;
    private Equipo visita;
    private int golesLocal;
    private int golesVisita;
    private int division;
    private int ganancia;

    public Partido(Equipo local, Equipo visita, int golesLocal, int golesVisita, int division, int ganancia) {
        this.local = local;
        this.visita = visita;
        this.golesLocal = golesLocal;
        this.golesVisita = golesVisita;
        this.division = division;
        this.ganancia = ganancia;
    }

    public Equipo getLocal() {
        return local;
    }

    public void setLocal(Equipo local) {
        this.local = local;
    }

    public Equipo getVisita() {
        return visita;
    }

    public void setVisita(Equipo visita) {
        this.visita = visita;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisita() {
        return golesVisita;
    }

    public void setGolesVisita(int golesVisita) {
        this.golesVisita = golesVisita;
    }

    public int getDivision() {
        return division;
    }

    public void setDivision(int division) {
        this.division = division;
    }

    public int getGanancia() {
        return ganancia;
    }

    public void setGanancia(int ganancia) {
        this.ganancia = ganancia;
    }
    
    

}
