package com.tmg;

import com.tmg.exceptions.PetValueOutOfBound;
import com.tmg.tamagotchi.Mascota;

public class App {
    public static void main(String[] args) {
        try {
            Mascota mascota = new Mascota(100, 5, false, "Juan");
            System.out.println(mascota.toString());
        } catch (PetValueOutOfBound e) {
            System.err.println(e.getMessage());
        }
    }
}
