/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VehículosYHerenciaBásica;

/**
 *
 * @author rinal
 */
public class Auto extends Vehiculo {
    
    private int cantidadPuertas;
       
    
    public Auto( String marca, String modelo, int cantidadPuertas ){
        
        super (marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
                
    }
    
    
    @Override // Al sobreescribir el metodo se citan los getters de la superclase
    public void mostrarInfo(){
        System.out.println("Marca: " + getMarca() +
                           ", Modelo: " + getModelo() +
                           ", Puertas: " + cantidadPuertas); 
        
    }
    
    @Override
    public String toString(){
      return  "Auto [ Marca: " + getMarca() +
              "Modelo: " + getModelo() +
              "Cantidad de Puertas: " + cantidadPuertas + "]";
        
    } 
    
}
