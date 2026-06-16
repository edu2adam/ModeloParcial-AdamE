package resol.AdamE.Ejercicio1;

import java.util.ArrayList;

public class Ejercicio1 {
    public static void ejecutar(){

        System.out.println("Ustede seleciono el Ejercicio 1");


        Auto auto1 = new Auto("ABC123", "Ford", 123456.2 ,4);
        Auto auto2 = new Auto("DFG123", "Toyota", 923456.5 ,2);
        Auto auto3 = new Auto("ZXA123", "Toyota", 1000000.8 ,4);
        Moto moto1 = new Moto("MOT123", "Yamaha", 123456789.321, 200);
        Moto moto2 = new Moto("MOT456", "Yamaha", 123123789.321, 300);
        Moto moto3 = new Moto("MOT789", "Yamaha", 12342131232189.321, 800);

        ArrayList <Vehiculo> catalogoVehiculo = new ArrayList<>();
        catalogoVehiculo.add(auto1);
        catalogoVehiculo.add(auto2);
        catalogoVehiculo.add(auto3);
        catalogoVehiculo.add(moto1);
        catalogoVehiculo.add(moto2);
        catalogoVehiculo.add(moto3);
        int contadorSuperiorA=0;
        for(Vehiculo vehiculo : catalogoVehiculo){
            //vehiculo.infoVehiculo();
            System.out.println(" "+vehiculo.getClass()+" Precio con Efectivo "+vehiculo.calcularMontoAlquiler(1, "Efectivo", 1));
            System.out.println(" "+vehiculo.getClass()+" Precio con Tarjeta "+vehiculo.calcularMontoAlquiler(1, "Tarjeta", 3));
            if(vehiculo.calcularMontoAlquiler(1, "Tarjeta", 3)>1000000){
                contadorSuperiorA++;
            }
        }

        System.out.println("Existen un total de "+contadorSuperiorA+" vehiculos cuyo monto es superior a $1.000.000 cuando se paga con tarjeta");


    }

}
