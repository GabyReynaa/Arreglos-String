/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arreglos_strings;

import java.util.Arrays;

/**
 *
 * @author PILARES
 */
public class Arreglos_Strings {

    //Ejemplo 1 
    //Declarar un arreglo tipo string
    public static void main(String[] args) {
        String [] mascotas={"Perro", "Gato","Hamster","Huron",""};
        
        //acceder a un valor al arreglo
        System.out.println("Mascota felina: "+mascotas[1]);
        mascotas[4]="Perico";
        System.out.println(Arrays.toString(mascotas));
        System.out.println("Cantidad de datos en el arreglo: ");
        System.out.println(mascotas.length+" elementos");
        
        //Ejercicio 1
        //Muestra el arrfeglo de las calificaciones de los alumnos
        //Las calificaciones son 8.8, 9.1,9.8,9.0,10.0
     
       double [] calificaciones={8.8, 9.1,9.8,9.0,10.0};
        System.out.println("Las calificaciones son: ");
        System.out.println(Arrays.toString(calificaciones));
        System.out.println("Las calificaciones son: "+Arrays.toString(calificaciones));
        
        
        //Ejercicio 2
        //Muestra el arreglo del nombre con la edad de los alumnos 
        //los datos son: "Ana","Luis","Nancy","Jorge,"Anabel"
        
        String []nombres={"Ana","Luis","Nancy","Jorge","Anabel"};
        System.out.println("Alunnos: "+Arrays.toString(nombres));
        
  
        //Ejercicio 3
        //Vamos a crear un doble arreglom y vamos a imprimir el nombre y la calificacion que le corresponde a cada alumno.
       
        
        for(int i=0; i<nombres.length;i++){
            System.out.println("Alumno: "+ nombres[i]+"\t Calificacion: "+calificaciones[i]);
            
        }
    }
    

      
    
}
