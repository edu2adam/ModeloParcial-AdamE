package resol.AdamE.Ejercicio2;

public class Habitacion {
    private String codigo;
    private String tipo;
    private int nochesReservadas;

    public Habitacion(String codigo, String tipo, int nochesReservadas){
        this.codigo=codigo;
        this.tipo=tipo;
        this.nochesReservadas=nochesReservadas;

    }

    public String getCodigoHabitacion(){
        return this.codigo;
    }
        public String getTipoHabitacion(){
        return this.tipo;
    }
        public int getNochesReservadasHabitacion(){
        return this.nochesReservadas;
    }
    public void actualizarCodigoHabitacion(String codigo){
        this.codigo=codigo;
    }
    public void actualizarTipo(String tipo){
        this.tipo=tipo;
    }
    public void actualizarnochesReservadas(int n){
        this.nochesReservadas=n;
    }

    public String datosHabitacion() {
        return "Código: " + codigo +
               "\nTipo: " + tipo +
               "\nNoches reservadas: " + nochesReservadas;
    }

}
