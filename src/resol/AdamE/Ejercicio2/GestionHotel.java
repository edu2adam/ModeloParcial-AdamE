package resol.AdamE.Ejercicio2;
import java.util.HashMap;
import java.util.Map;

public class GestionHotel {

    private Map<String,Habitacion>habitaciones;

    public GestionHotel(){
        habitaciones=new HashMap<>();
    }
    void registrarHabitacion(Habitacion h){
        String codigo = h.getCodigoHabitacion();

        if(habitaciones.containsKey(codigo)){//Si la habitacion existe
            Habitacion existe= habitaciones.get(codigo);
            int nuevaNoches=existe.getNochesReservadasHabitacion()+h.getNochesReservadasHabitacion();
            existe.actualizarnochesReservadas(nuevaNoches);
        }
        else{
            habitaciones.put(codigo, h);//La agrega al map si la habitación no existe
        }

    }

    public Habitacion buscarHabitacion(String codigo) throws HabitacionNoEncontradaException {
        if(habitaciones.containsKey(codigo)){
            return habitaciones.get(codigo);
        }
        else{
            throw new HabitacionNoEncontradaException("Error: La habitación con código [" + codigo + "] no existe en el sistema");
        }


    }




}
