/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FigurasGeométricasYMétodosAbstractos;

/**
 *
 * @author rinal
 */
public class  Circulo extends  Figura {
    
    private double radio;
    
    
    public Circulo (String nombre, double radio){
        super(nombre);
        this.radio = radio;
        
    }
     
    
    
    @Override
    public double calcularArea(){
        return Math.PI *radio + radio;
    
    }

    @Override
    public String toString() {
        return "Circulo{" + "radio=" + radio + '}';
    }
    
    
    
}



