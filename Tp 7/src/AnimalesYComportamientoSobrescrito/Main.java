/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AnimalesYComportamientoSobrescrito;

import java.util.ArrayList;

/**
 *
 * @author rinal
 */
public class Main {
    
    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<>();
    
        animales.add(new Perro("Firulais","Canino"));
        animales.add(new Gato("Mishi","Felino"));
        animales.add(new Vaca("Lola", "Bovino"));

        for (Animal a : animales) {
            a.describirAnimal();   // método común
            a.hacerSonido();       // polimorfismo: cada clase ejecuta su propio sonido
           
           }
        }
        
        
        
}

