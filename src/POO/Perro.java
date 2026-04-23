/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Mercado
 */
public class Perro {
    
    //Atributo
    String nombre;
    String raza;

    
    //Construnctor
    public Perro(String nombre, String raza) {
        this.nombre = nombre;
        this.raza = raza;
    }
    
    //Metodos
    void ladrar(){
     
        System.out.println(nombre +"Guau! Guau!");
    }
    
  

     
    
}
