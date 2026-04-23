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
public class mainAlumno {
     public static void main(String[] args) {
    
    String nombre = JOptionPane.showInputDialog("ingresa tu nombre...");
    String nota = JOptionPane.showInputDialog("ingresa la nota...");
    
    

       Alumno alumno6 = new Alumno(nombre,nota);
    
    
      alumno6.aprobado();
     
    
     
     
     }
  
}           