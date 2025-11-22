/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AnimalesYComportamientoSobrescrito;

/**
 *
 * @author rinal
 */
public abstract class Animal {
    private String nombre;
    private String especie;
    
    public Animal (String nombre, String especie){
        this.nombre = nombre;
        this.especie = especie;
        
    }

    public String getNombre() {
        return nombre;
    }
  

    public String getEspecie() {
        return especie;
    }
           
    
    public abstract void hacerSonido();
             
    
          
    public  void describirAnimal(){       
       System.out.println("Este es un " + nombre);
    } 
    
    
}
