
package arreglos;


public class BucleForEach {
    
    String[] nombre = {"Husay","Kevin","Guisela","Carmen Elisa","Dagoberto"};
    
    public void metodoLength(){
        
    for(int i = 0 ; i<=nombre.length ; i++){//aca empieza la magia
        
        System.out.println(nombre[i]);//aqui esta la magia
        
    }
    
    }
    
    public void metodoForEach(){
        
    for(String i:nombre){
        System.out.println("Nombre: "+i);
    }
    
    }
    
    
}
