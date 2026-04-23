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
public class Alumno {
    //Atributos 
    String nombre;
    String  nota;

    public Alumno(String nombre, String nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

     
    //Metodos
    void aprobado(){   
        if (Integer.parseInt(nota)>=6); {
            JOptionPane.showMessageDialog(null, "el alumno esta desaprobado..");
            
  
        }else {
            
            JOptionPane.showMessageDialog(null, "felicidades esta aprobado..");
        }
     
    
    }
   
    
    
 
            
}

