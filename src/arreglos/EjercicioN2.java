
/* Leer 5 numeros, guardarlos en un arrglo y mostrarlo en el orden inverso al introducido*/

package arreglos;

import java.util.Scanner;

/**
 *
 * @author Administrador
 */
public class EjercicioN2 {
    
    Scanner entrada = new Scanner(System.in);
    float[] numero = new float[5];
    
    public void ejercicioN2() {
        
        
        System.out.println("Ejercicio numero 2");
        for(int i = 0; i<5; i++){
            System.out.print((i+1)+"Digite el numero:");
        numero[i] = entrada.nextFloat();
        }
        
        for(int i=5;i>=0;i--){
            System.out.println("Mostrar datos: "+i);
        }
    
    }
}
