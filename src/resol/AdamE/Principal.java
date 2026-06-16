package resol.AdamE;
import java.util.Scanner;
import resol.AdamE.Ejercicio1.Ejercicio1;
import resol.AdamE.Ejercicio2.Ejercicio2;


public class Principal {

    public static void main (String[] args){

        System.out.println("Para ejecutar Ejercicio 1 marque 1");
        System.out.println("Para ejecutar Ejercicio 2 marque 2");
        int option=0;
        Scanner sc = new Scanner(System.in);
        option = sc.nextInt();

        switch(option){
            case 1:
                //System.out.println("Selecciono Ejercicio 1");
                Ejercicio1.ejecutar();
                break;
            case 2:
                //System.out.println("Selecciono Ejercicio 2");
                Ejercicio2.ejecutar();
                break;
            default:
                System.out.println("Opción invalida");
                break;
        }
        sc.close();


    }


}
