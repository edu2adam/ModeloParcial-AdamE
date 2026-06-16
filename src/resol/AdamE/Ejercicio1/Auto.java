package resol.AdamE.Ejercicio1;

public class Auto extends Vehiculo {
    private int cantidadPuertas;
    private double conceptoDeCategoríaDeConfort;
    private String className="Auto";

    public Auto(String patente, String marca, double precioBase ,int cantidadPuertas){
        super(patente, marca, precioBase);
        this.cantidadPuertas=cantidadPuertas;
        if(cantidadPuertas>=4){
            this.conceptoDeCategoríaDeConfort=0.1;
        }
        else {
            this.conceptoDeCategoríaDeConfort=0;
        }
        
    }

    public String getClaseName(){
        return this.className;
    }

        public double getcantidadPuertas(){
        return this.cantidadPuertas;
    }
        public double getconceptoDeCategoríaDeConfort(){
        return this.conceptoDeCategoríaDeConfort;
    }
    @Override
    public void infoVehiculo(){
        info();
        System.out.println("cantidad de puertas: "+this.cantidadPuertas +" recargo confort "+ this.conceptoDeCategoríaDeConfort);
    }

    @Override
    public double calcularPrecioBaseFinal(){
        double precio=0;
        
        precio=getPrecioBase()+getPrecioBase()*getconceptoDeCategoríaDeConfort();

        return precio;
    }
    



}
