package resol.AdamE.Ejercicio1;

public abstract class Vehiculo implements MontoAlquiler {

    private String patente;
    private String marca;
    private double precioBase;

    
    public Vehiculo(String patente, String marca, double precioBase){
        this.patente= patente;
        this.marca= marca;
        this.precioBase=precioBase;
    }

        public double getPrecioBase(){
        return this.precioBase;
    }
    public void info(){
        System.out.println("patente: "+this.patente +" marca "+ this.marca);
    }
    public abstract void infoVehiculo();

    public abstract double calcularPrecioBaseFinal();


    @Override
    public double calcularMontoAlquiler(int dias, String metodoPago, int cuotas){
        double precioFinalAlquiler=0;
        
        if(metodoPago.equalsIgnoreCase("Efectivo")){
            precioFinalAlquiler=calcularPrecioBaseFinal()*dias*0.85;
        }
        else if(metodoPago.equalsIgnoreCase("Tarjeta")){
            precioFinalAlquiler=calcularPrecioBaseFinal()*dias*(1 + (0.10 * cuotas));
        }

        return precioFinalAlquiler;
    }

}
