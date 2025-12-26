

/*pedir 5 numeros, guardarlos en un arreglo y mostrarlos en el mismo orden
introducido*/

package arreglos;

import java.util.Scanner;

/**
 *
 * @author Administrador
 */
public class EjercicioN1 {
    Scanner entrada = new Scanner(System.in);
    float[] numeros = new float[5];
    
    public void entrada(){
        System.out.println("Guardamos datos en el arreglo: ");
        for(int i = 0; i<5;i++){
            System.out.print((i+1)+". Digite numero: ");
        numeros[i] = entrada.nextFloat();
        }
        
        for(float i:numeros){
            System.out.println(i);
        }
    
    }
}
