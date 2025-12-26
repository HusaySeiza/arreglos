
package arreglos;


import javax.swing.JOptionPane;

public class LlenarArreglo {
    
    
    

    private int nElementos = Integer.parseInt(JOptionPane.showInputDialog("Digite numero de elementos: "));
    char[] arreglo = new char[nElementos];

    public LlenarArreglo() {
    }

    
    
    public void arreglo(){
    for(int i=0; i < nElementos ; i++){
        arreglo[i]= JOptionPane.showInputDialog("Digite una letra "+(i+1)).charAt(0);
        
        }
    }
    
    public void mostrarArregloSinCiclo(){
        System.out.println("Las letras en el arreglo es: \n"
                );
        

    }
    
    public void mostrarArregloCiclo(){
        for(int i = 0; i<nElementos; i++){
            System.out.print(arreglo[i]);        
        }
        System.out.println("\n");
    
    
    }
}
