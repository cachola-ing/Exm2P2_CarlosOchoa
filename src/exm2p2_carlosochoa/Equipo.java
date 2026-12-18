/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exm2p2_carlosochoa;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author Carlos Antonio
 */
public class Equipo {
    private String nombre;
    private int puntos;
    private double capital;
    private int competicion;
    private int def;
    private int med;
    private int atq;
    private ArrayList<Equipo> restantes = new ArrayList<>();

    public Equipo(String nombre, int puntos, int competicion, int def) {
        this.nombre = nombre;
        this.puntos = puntos;
        this.capital = capital;
        this.competicion = competicion;
        this.def = def;
        this.med = med;
        this.atq = atq;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public double getCapital() {
        return capital;
    }

    public void setCapital(double capital) {
        this.capital = capital;
    }

    public int getCompeticion() {
        return competicion;
    }

    public void setCompeticion(int competicion) {
        this.competicion = competicion;
    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public int getMed() {
        return med;
    }

    public void setMed(int med) {
        this.med = med;
    }

    public int getAtq() {
        return atq;
    }

    public void setAtq(int atq) {
        this.atq = atq;
    }

    public ArrayList<Equipo> getRestantes() {
        return restantes;
    }

    public void setRestantes(ArrayList<Equipo> restantes) {
        this.restantes = restantes;
    }
    
      void cargarRestantes() {
        restantes.clear();
        puntos = 0;
        switch (competicion) {
            case 4:
                restantes.add(new Equipo("Chelsea", 84, 87, 90));
                restantes.add(new Equipo("Real Betis", 78, 82, 84));
                restantes.add(new Equipo("Fiorentina", 80, 83, 85));
                restantes.add(new Equipo("Crystal Palace", 82, 83, 85));
                restantes.add(new Equipo("Strasbourg", 77, 81, 82));
                restantes.add(new Equipo("Mainz 05", 79, 82, 83));
                restantes.add(new Equipo("Rayo Vallecano", 78, 81, 82));
                restantes.add(new Equipo("AZ Alkmaar", 76, 81, 83));
                restantes.add(new Equipo("Rapid Wien", 73, 77, 78));
                restantes.add(new Equipo("Jagiellonia", 72, 76, 78));
                break;
            case 3:
                restantes.add(new Equipo("Aston Villa", 85, 87, 89));
                restantes.add(new Equipo("AS Roma", 84, 86, 87));
                restantes.add(new Equipo("Tottenham", 83, 86, 89));
                restantes.add(new Equipo("Athletic Club", 85, 84, 84));
                restantes.add(new Equipo("Lazio", 82, 84, 85));
                restantes.add(new Equipo("Real Sociedad", 82, 85, 84));
                restantes.add(new Equipo("Fenerbahce", 79, 84, 86));
                restantes.add(new Equipo("Porto", 84, 85, 86));
                restantes.add(new Equipo("Ajax", 77, 82, 84));
                restantes.add(new Equipo("Olympiacos", 79, 82, 83));
                break;
            case 2:
                restantes.add(new Equipo("Real Madrid", 90, 91, 94));
                restantes.add(new Equipo("Manchester City", 88, 94, 93));
                restantes.add(new Equipo("Bayern Munich", 88, 90, 92));
                restantes.add(new Equipo("Liverpool", 88, 89, 92));
                restantes.add(new Equipo("Barcelona", 84, 91, 93));
                restantes.add(new Equipo("Paris Saint-Germain", 84, 90, 94));
                restantes.add(new Equipo("Arsenal", 87, 90, 88));
                restantes.add(new Equipo("Inter de Milan", 90, 87, 87));
                restantes.add(new Equipo("Atletico de Madrid", 90, 85, 86));
                restantes.add(new Equipo("Borussia Dortmund", 82, 85, 88));
                break;
            case 1:
                restantes.add(new Equipo("Argentina", 92, 91, 91));
                restantes.add(new Equipo("Francia", 95, 91, 94));
                restantes.add(new Equipo("Brasil", 95, 99, 93));
                restantes.add(new Equipo("España", 95, 92, 99));
                restantes.add(new Equipo("Inglaterra", 90, 90, 91));
                restantes.add(new Equipo("Portugal", 95, 89, 99));
                restantes.add(new Equipo("Alemania", 95, 98, 88));
                restantes.add(new Equipo("Países Bajos", 89, 87, 88));
                restantes.add(new Equipo("Uruguay", 88, 85, 87));
                restantes.add(new Equipo("Honduras", 150, 150, 150));
                break;
        }

    }

    Partido jugarPartido() {
        Random random = new Random();
        int ganancia = 0;
        int golesLocal = 0;
        int golesVisita = 0;
        int randLocalía = random.nextInt(2);
        Equipo visita;
        Equipo local;
        if (randLocalía == 0) {
            local = restantes.removeFirst();
            visita = this;
        } else {
            local = this;
            visita = restantes.removeFirst();
        }
        for (int i = 0; i < 90; i++) {
            // ==========================
            // ATAQUE DEL EQUIPO LOCAL
            // ==========================
            int rand1 = random.nextInt(101);
            int rand2 = random.nextInt(101);
            int oportunidadLocal = (local.getAtq() + local.getMed()) / 2;
            int efectividadLocal = (local.getAtq() + (100 - visita.getDef())) / 2;
            if (rand1 < oportunidadLocal && rand2 < efectividadLocal) {
                int randGol = random.nextInt(101);
                if (randGol < 5) {
                    golesLocal++;
                }
            }
            // ==========================
            // ATAQUE DEL EQUIPO VISITA
            // ==========================
            rand1 = random.nextInt(101);
            rand2 = random.nextInt(101);
            int oportunidadVisita = (visita.getAtq() + visita.getMed()) / 2;
            int efectividadVisita = (visita.getAtq() + (100 - local.getDef())) / 2;
            if (rand1 < oportunidadVisita && rand2 < efectividadVisita) {
                int randGol = random.nextInt(101);

                if (randGol < 5) {
                    golesVisita++;
                }
            }
        }
        if (competicion == 1) {
            if (golesLocal == golesVisita) {
                int penales = random.nextInt(2);
                if (penales == 0) {
                    golesLocal++;
                } else {
                    golesVisita++;
                }
            }
        }
        if (golesLocal == golesVisita) {
            puntos++;
            switch (competicion) {
                case 4:
                    capital += 500;
                    ganancia = 500;
                    break;
                case 3:
                    capital += 1500;
                    ganancia = 1500;
                    break;
                case 2:
                    capital += 3000;
                    ganancia = 3000;
                    break;
                case 1:
                    capital += 5000;
                    ganancia = 5000;
                    break;
            }
        } else if ((randLocalía == 0 && golesVisita > golesLocal) || (randLocalía == 1
                && golesVisita < golesLocal)) {
            puntos += 3;
            switch (competicion) {
                case 4:
                    capital += 1000;
                    ganancia = 1000;
                    break;
                case 3:
                    capital += 3000;
                    ganancia = 3000;
                    break;
                case 2:
                    capital += 6000;
                    ganancia = 6000;
                    break;
                case 1:
                    capital += 10000;
                    ganancia = 10000;
                    break;
            }
        } else {
            switch (competicion) {
                case 4:
                    capital += 250;
                    ganancia = 250;
                    break;
                case 3:
                    capital += 750;
                    ganancia = 750;
                    break;
                case 2:
                    capital += 1500;
                    ganancia = 1500;
                    break;
                case 1:
                    capital += 2500;
                    ganancia = 2500;
                    break;
            }
        }
        Partido resultado = new Partido(local, visita, golesLocal, golesVisita, competicion,
                ganancia);
        return resultado;

    }
    
    void entrenar(){
        
    }
    
}
