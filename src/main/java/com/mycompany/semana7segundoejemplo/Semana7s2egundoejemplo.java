/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana7segundoejemplo;

/**
 *
 * @author ASUS ROG STRIX
 */
public class Semana7s2egundoejemplo {

    public static void main(String[] args) {
        
        // Comprobar si el peso registrado del alumno es bajo, normal, 
        //tiene sobrepeso u obesidad
       
        int pesoAlumno = 100;//peso en kg
        
        if (pesoAlumno<40){
            System.out.println("el alumno esta bajo de peso");
            
        } else if (pesoAlumno>=40 && pesoAlumno<=50){
            System.out.println("el alumno tiene buen peso");
            
        } else if (pesoAlumno>50 && pesoAlumno<60){
            
            System.out.println("el alumno tiene sobrepeso");
        }else{
            System.out.println("el alumno tiene obesidad");
        }
               
        // Calificaciones
        
        char calificacion = 'D';
        
        switch (calificacion) {
            
            case 'A':
                System.out.println("Excelente");
                break;
            
            
            case 'B':
                System.out.println("Bueno");
                break;
            
            case 'C':
                System.out.println("Regular ok");
                break;
            
            case 'D':
                System.out.println("Malo ok");
                break;
                
            default:
                System.out.println("Calificacion no valida");
                break;
        }
        
        
        
        
    }
}
