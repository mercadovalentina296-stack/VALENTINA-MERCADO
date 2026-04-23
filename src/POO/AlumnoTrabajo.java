/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Mercado
 */
public class AlumnoTrabajo {
    //Atributos 
    String nombre;
    int edad;
    double promedio;

    public AlumnoTrabajo(String nombre, int edad, double promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }
    
    //Metodo
    
    public void estudiar() {
        System.out.println(nombre + "esta estudiando");
    }
   
    public void mostrarInfo() {
        System.out.println("nombre: " + nombre + "Edad" + edad +"Promedio:" + promedio);
    }
        
    
    
    
    
    
}
