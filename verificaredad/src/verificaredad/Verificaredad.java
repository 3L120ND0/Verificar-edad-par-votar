
package verificaredad;
import java.util.Scanner;

public class Verificaredad {
    
    public static boolean puedoVotar(int edad){
        return edad >= 18;
    }
    
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       
       System.out.print("Ingrese su edad: ");
       int edad = scanner.nextInt();
       
       if(puedoVotar(edad)){
           System.out.println("Usted es elegible para Votar. ");
       }else{
           System.out.print("Usted NO es elegible para Votar. ");
       }
       
       scanner.close();
    }
    
}
