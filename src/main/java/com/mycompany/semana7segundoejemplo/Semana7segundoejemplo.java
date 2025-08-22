/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana7segundoejemplo;

/**
 *
 * @author ASUS ROG STRIX
 */
public class Semana7segundoejemplo {

    public static void main(String[] args) {
        
        // Comprobar si el peso registrado del alumno es bajo, normal o sobrepeso
       
        int alumno = 100;//peso en kg
        
        if (alumno<40){
            System.out.println("el alumno esta bajo peso");
            
        } else if (alumno>=40 && alumno<=50){
            System.out.println("el alumno tiene buen peso");
        } else if (alumno>50 && alumno<60){
            
            System.out.println("el alumno tiene sobrepeso");
        }else{
            System.out.println("el alumnno tiene obesidad");
        }
               
        // Calificaciones
        
        char calificacion = 'D';
        
        switch (calificacion) {
            
            case 'A':
                System.out.println("Excelente");
                break;
            
            
            case 'B':
                System.out.println("Bueno holii");
                break;
            
            case 'C':
                System.out.println("Regular");
                break;
            
            case 'D':
                System.out.println("Malo kkkkkkkkkk");
                break;
                
            default:
                System.out.println("Calificacion no valida");
                break;
        }
        
        
        
        
    }
}
