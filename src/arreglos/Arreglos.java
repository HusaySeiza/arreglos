
package arreglos;


import javax.swing.JOptionPane;

public class Arreglos {

    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Bienvenido al curso de Java\n"
                + "este capitulo es de Arreglos");
       int opc = Integer.parseInt(JOptionPane.showInputDialog("Digite una opcion: \n"
               + "1. Llenar un Arreglo\n"
               + "2. Bucle For Each\n"
               + "3. Ejercicio N° 1\n"
               + "4. Ejercicio N°2"));
       
       switch(opc){
           case 1:
               LlenarArreglo obj1 = new LlenarArreglo() ;
               obj1.arreglo();
               obj1.mostrarArregloSinCiclo();
               obj1.mostrarArregloCiclo();
               break;
           case 2:
               BucleForEach obj2 = new BucleForEach();
               int opc2 = Integer.parseInt(JOptionPane.showInputDialog("Seleccione: \n"
                       + "1 Bucle Length\n"
                       + "2 Bucle For Each"));
                    switch(opc2){
                        case 1:
                            obj2.metodoLength();
                            break;
                        case 2:
                            obj2.metodoForEach();
                            break;
                        default:
                            System.out.println("ERROR"); 
                        }
                    break;
           case 3:
               EjercicioN1 obj3 = new EjercicioN1();
               obj3.entrada();
               break;
           case 4:
               EjercicioN2 obj4 = new EjercicioN2();
               obj4.ejercicioN2();
               break;
       }
        }
        
    }
    

