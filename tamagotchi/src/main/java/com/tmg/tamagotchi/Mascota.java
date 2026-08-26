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
        if (humor == 0) {
            return "Sin humor";
        }
        String[] states = { "Muy enojado", "Enojado", "Neutral", "Contento", "Chocho" };
        return states[this.humor - 1];
    }

    private void morir() {
        this.humor = 0;
        this.dead = true;
    }

    private boolean didSomethingNTimesInARow(String action, int n) {
        if (history.size() < n) {
            return false;
        }
        for (int i = history.size() - n; i < history.size(); i++) {
            if (!history.get(i).equals(action)) {
                return false;
            }
        }
        return true;
    }

    private void setHumor(int humor) {
        if (humor < 0) {
            this.humor = 0;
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
        int energyNext = (int) (energyNow + (energyNow * (percentage / 100.0)));
        int nextHumor = getHumor() + humorToAdd;

        setEnergy(energyNext);

        if (!dead) {
            setHumor(nextHumor);

            if (getHumor() == 0) {
                dormir();
            }
        }
    }

    public boolean comer() {
        if (dead) {
            return false;
        }

        if (sleeping) {
            return false;
        }

        if (didSomethingNTimesInARow("ComerOBeber", 4)) {
            morir();
            addToHistory("ComerOBeber");
            return true;
        }

        int humorToAdd = 1;

        if (didSomethingNTimesInARow("ComerOBeber", 2)) {
            humorToAdd = -1;
        }

        action(10, humorToAdd);
        addToHistory("ComerOBeber");

        return true;
    }

    public boolean beber() {
        if (dead) {
            return false;
        }

        if (sleeping) {
            return false;
        }

        if (didSomethingNTimesInARow("ComerOBeber", 4)) {
            morir();
            addToHistory("ComerOBeber");
            return true;
        }

        int humorToAdd = 1;

        if (didSomethingNTimesInARow("ComerOBeber", 2)) {
            humorToAdd = -1;
        }

        action(5, humorToAdd);
        addToHistory("ComerOBeber");

        return true;
    }

    public boolean correr() {
        if (dead) {
            return false;
        }

        if (sleeping) {
            return false;
        }

        action(-35, -2);
        addToHistory("CorrerOSaltar");

        if (didSomethingNTimesInARow("CorrerOSaltar", 3) && !dead) {
            dormir();
        }

        return true;
    }

    public boolean saltar() {
        if (dead) {
            return false;
        }

        if (sleeping) {
            return false;
        }

        action(-15, -2);
        addToHistory("CorrerOSaltar");

        if (didSomethingNTimesInARow("CorrerOSaltar", 3) && !dead) {
            dormir();
        }

        return true;
    }

    public boolean dormir() {
        if (dead) {
            return false;
        }

        if (sleeping) {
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

        if (!sleeping) {
            return false;
        }

        setSleeping(false);

        int nextHumor = getHumor() - 1;
        setHumor(nextHumor);

        addToHistory("Despertar");

        if (getHumor() == 0) {
            dormir();
        }

        return true;
    }

}
