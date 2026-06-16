package resol.AdamE.Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
    public static void ejecutar(){
        System.out.println("Ustede seleciono el Ejercicio 2");

        GestionHotel hotel = new GestionHotel();

        // Carga de datos de prueba (incluyendo códigos repetidos)
        hotel.registrarHabitacion(new Habitacion("H101", "Suite", 3));
        hotel.registrarHabitacion(new Habitacion("H102", "Estándar", 2));
        hotel.registrarHabitacion(new Habitacion("H103", "Suite", 5));
        hotel.registrarHabitacion(new Habitacion("H101", "Suite", 2)); // repetido -> suma 2 a las noches
        hotel.registrarHabitacion(new Habitacion("H104", "Suit", 4));
        Habitacion habitacion5 = new Habitacion("H105", "Estandar", 5);
        hotel.registrarHabitacion(habitacion5);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el código de la habitación a buscar: ");
        String codigo = scanner.nextLine().trim();

        try {
            Habitacion encontrada = hotel.buscarHabitacion(codigo);
            System.out.println("Datos de la habitación: " + encontrada.datosHabitacion());
        } catch (HabitacionNoEncontradaException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }


    }    
}
