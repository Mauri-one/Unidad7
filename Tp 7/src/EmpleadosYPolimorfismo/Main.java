/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EmpleadosYPolimorfismo;

import java.util.ArrayList;

/**
 *
 * @author rinal
 */
public class Main {
    
    public static void main ( String []Args){
    
    ArrayList < Empleado> empleados = new ArrayList <>();
    
    empleados.add(new EmpleadoPlanta("Carlos", 1.50000));
    empleados.add(new EmpleadoTemporal("Juan", 1.200, 90));        
    
    
    for (Empleado e: empleados){
        System.out.println("Empleado: " + e.getNombre() + e.calcularSueldo());
        
        if (e instanceof EmpleadoPlanta){
            
            System.out.println("Es empleado de Planta");
            
        }else if (e instanceof EmpleadoTemporal){
        
        System.out.println("Es empleado Temporal");
    }
}
    
    
}

}