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
public class mainAuto {
   
       public static void main(String[] args) {
     
           String marca = JOptionPane.showInputDialog("ingresa tu marca");
           String modelo = JOptionPane.showInputDialog("ingresar el modelo");
           
           
          Auto autito1 = new Auto(marca,modelo);
          
          autito1.arrancar();
           
           
           
       }    
    
}
