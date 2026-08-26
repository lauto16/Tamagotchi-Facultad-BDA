package com.tmg.tamagotchi;

import java.util.ArrayList;
import com.tmg.exceptions.PetValueOutOfBound;

public class Mascota {
    private String name;
    private int energy;
    private int humor;
    private boolean sleeping;
    private boolean dead = false;
    private ArrayList<String> history = new ArrayList<>();

    public Mascota(int energy, int humor, boolean sleeping, String name) throws PetValueOutOfBound {

        if (energy < 0 || energy > 100) {
            throw new PetValueOutOfBound(
                    "El valor de energia debería estar entre 0 y 100. Valor actual de energía: " + energy);
        }

        if (humor < 1 || humor > 5) {
            throw new PetValueOutOfBound(
                    "El valor de humor debería estar entre 1 y 5. Valor actual de humor: " + humor);
        }

        this.energy = energy;
        this.humor = humor;
        this.sleeping = sleeping;
        this.name = name;
    }

    public String toString() {
        String s = "Nombre: " + this.name
                + " Energía: " + this.energy
                + " Alegría: " + getHumorAsString()
                + " Duerme: " + (this.sleeping ? "Sí" : "No")
                + " Vive: " + (this.dead ? "No" : "Sí");

        return s;
    }

    public ArrayList<String> getHistory() {
        return history;
    }

    private void addToHistory(String action) {
        history.add(action);
    }

    public boolean getSleeping() {
        return this.sleeping;
    }

    private void setSleeping(boolean sleeping) {
        this.sleeping = sleeping;
    }

    public int getEnergy() {
        return energy;
    }

    public int getHumor() {
        return humor;
    }

    private String getHumorAsString() {
        String[] states = { "Muy enojado", "Enojado", "Neutral", "Contento", "Chocho" };
        return states[this.humor - 1];
    }

    private void morir() {
        this.humor = 0;
        this.dead = true;
    }

    private boolean didSomethingNTimesInARow(String action, int n) {
        for (int x = n; x < history.size(); x++) {
            String actionHistory = history.get(x);
            if (actionHistory != action) {
                return false;
            }
        }
        return true;
    }

    private void setHumor(int humor) {
        if (humor == 0 || humor < 0) {
            this.humor = 0;
            dormir();
        } else if (humor > 5) {
            this.humor = 5;
        } else {
            this.humor = humor;
        }
    }

    private void setEnergy(int energy) {
        if (energy <= 0) {
            this.energy = 0;
            morir();
        } else if (energy > 100) {
            this.energy = 100;
        } else {
            this.energy = energy;
        }
    }

    private void action(int percentage, int humorToAdd) {
        int energyNow = getEnergy();
        int energyNext = (int) (energyNow + (energyNow * (percentage / 100)));
        int nextHumor = getHumor() + humorToAdd;
        setEnergy(energyNext);
        setHumor(nextHumor);
    }

    public boolean comer() {
        if (dead) {
            return false;
        }
        if (sleeping) {
            return false;
        }

        if (didSomethingNTimesInARow("Comer", 2) && !(didSomethingNTimesInARow("Comer", 4))) {
            setHumor(getHumor() - 1);
        }

        else if (didSomethingNTimesInARow("Comer", 4)) {
            morir();
        }

        action(10, 1);
        addToHistory("Comer");
        return true;
    }

    public boolean beber() {
        if (dead) {
        }
        if (sleeping) {
            return false;
        }
        action(5, 1);
        addToHistory("Beber");
        return true;
    }

    public boolean correr() {
        if (dead) {
            return false;

        }

        if (sleeping) {
            return false;
        }

        else if (didSomethingNTimesInARow("CorrerOSaltar", 2)) {
            dormir();
        }

        action(-35, -2);
        addToHistory("CorrerOSaltar");
        return true;
    }

    public boolean saltar() {
        if (dead) {
        }
        if (sleeping) {
            return false;
        }

        else if (didSomethingNTimesInARow("CorrerOSaltar", 2)) {
            dormir();
        }

        action(-15, -2);
        addToHistory("CorrerOSaltar");
        return true;
    }

    public boolean dormir() {
        if (dead) {
            return false;
        }
        setSleeping(true);
        int nextEnergy = getEnergy() + 25;
        int nextHumor = getHumor() + 2;
        setEnergy(nextEnergy);
        setHumor(nextHumor);
        addToHistory("Dormir");
        return true;
    }

    public boolean despertar() {
        if (dead) {
            return false;
        }
        setSleeping(false);
        int nextHumor = getHumor() - 1;
        setHumor(nextHumor);
        addToHistory("Despertar");
        return true;
    }

}
