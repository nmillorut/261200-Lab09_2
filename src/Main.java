package oop.lsp;

import java.util.ArrayList;
import java.util.List;


public class Main {

    public static void main(String[] args) {

        List<Moveable> birds = new ArrayList<>();

        birds.add(new Penguin());
        birds.add(new Ostrich());
        birds.add(new Sparrow());
        birds.add(new Eagle());

        System.out.println("All birds moving:");
        for (Moveable bird : birds) {
            bird.move();
        }

        System.out.println("\nFlying birds only:");
        List<Flyable> flyingBirds = new ArrayList<>();
        flyingBirds.add(new Sparrow());
        flyingBirds.add(new Eagle());

        for (Flyable bird : flyingBirds) {
            bird.fly();
        }

    }
}