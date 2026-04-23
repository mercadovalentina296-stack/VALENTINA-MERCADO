/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;
import javax.swing.JOptionPane;

/**
 *
 * @author Mercado
 */
public class Auto {
    
    //Atributos
    String  marca;
    String modelo;

    public Auto(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }


   //Metodos
    void arrancar () {
         JOptionPane.showMessageDialog(null,"el auto esta prendido.......");
    }
   
    
}
