/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FigurasGeométricasYMétodosAbstractos;

import java.util.ArrayList;

/**
 *
 * @author rinal
 */
public class Main {
   public static void main (String []args ) {
       ArrayList <Figura> figuras = new ArrayList<>();
       
       figuras.add(new Circulo ("Circulo", 5));
       figuras.add(new Rectangulo("Rectangulo", 3, 5));

       for  (Figura f: figuras) {
           System.out.println("Figura: " + f.getNombre() + 
                              ", Área: " + f.calcularArea());
       }
       
       
       
   }
}
