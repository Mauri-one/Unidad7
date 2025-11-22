/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FigurasGeométricasYMétodosAbstractos;

import FigurasGeométricasYMétodosAbstractos.Figura;

/**
 *
 * @author rinal
 */
public class Rectangulo extends Figura{
    
    private double ancho;
    private double largo;
    
    public Rectangulo( String nombre, double ancho, double largo){
        super(nombre);
        this.ancho = ancho;    
        this.largo = largo;    
    
    }

    
    @Override
    public double calcularArea() {
        return ancho * largo;
    }
    
    
    @Override
    public String toString() {
        return "Rectangulo{" + "ancho=" + ancho + ", largo=" + largo + '}';
    }
            
            
}
