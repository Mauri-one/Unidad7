/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EmpleadosYPolimorfismo;

/**
 *
 * @author rinal
 */
public class EmpleadoTemporal extends Empleado{
  
    private double precioHora;
    private double cantHorasTrabajadas;
    
    public EmpleadoTemporal( String nombre, double precioHora, double cantHorasTrabajadas){
        super(nombre);
        this.precioHora = precioHora;
        this.cantHorasTrabajadas = cantHorasTrabajadas;
    }

    @Override
    public double calcularSueldo() {
       return precioHora * cantHorasTrabajadas; 
    }
    
    
    
    
    public String toString(){
        return "EmpleadoTemporal{Nombre: " + getNombre() + "}";
     
                
                
    }
}




