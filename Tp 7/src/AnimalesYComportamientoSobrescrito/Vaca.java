/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AnimalesYComportamientoSobrescrito;

/**
 *
 * @author rinal
 */
  
    public class Vaca extends Animal {
        
    
    public Vaca(String nombre, String especie) {
        super(nombre,especie);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Muuu!");
    }
    
}
