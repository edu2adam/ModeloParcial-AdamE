package resol.AdamE.Ejercicio1;

public class Moto extends Vehiculo {
    private int cilindrada;
    private double recargo;
    private String className="Moto";

    public Moto(String patente, String marca, double precioBase ,int cilindrada){
        super(patente, marca, precioBase);
        this.cilindrada=cilindrada;
        if(cilindrada<=250){
            this.recargo=0;
        }
        else if(cilindrada>250 && cilindrada<=500){
            this.recargo=0.1;
        }
        else if(cilindrada>500){
            this.recargo=0.25;
        }
    }
        public double getRecargo(){
        return this.recargo;
    }

    public String getClaseName(){
        return this.className;
    }
    @Override
    public void infoVehiculo(){
        info();
        System.out.println("cantidad de cilindrada: "+this.cilindrada +" recargo recargo "+ this.recargo);
    }
    @Override
    public double calcularPrecioBaseFinal(){
        double precio=0;
        precio=getPrecioBase()+getPrecioBase()*getRecargo();

        return precio;
    }
    

}
