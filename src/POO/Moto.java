/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Mercado
 */
public class Moto {
    
    //Atributos 
    String marca;
    String modelo;
    int cilindrada;
    int velocidad;
    
    //Constructor

    public Moto(String marca, String modelo, int cilindrada, int velocidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.cilindrada = cilindrada;
        this.velocidad = velocidad;
    }
    
    //Metodos
    
    void acelerar(){
        velocidad +=20;
        System.out.println("Velocidad actual " + velocidad);
    }
    
    void prenderLuces(){
        
        System.out.println("Las luces de la moto estan prendidas");
    }
    
    
    
    
    
    
    
    
    
    
}
