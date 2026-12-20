package logica.tarjeta;

public class ResumenCliente {
    private final String nombreCliente;
    private int numeroRepostajes;
    private double litrosTotales;
    private double gastoTotal;

    public ResumenCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombreC() {
        return nombreCliente;
    }

    public int getNumeroRepostajes() {
        return numeroRepostajes;
    }

    public double getLitrosTotales() {
        return litrosTotales;
    }

    public double getGastoTotal() {
        return gastoTotal;
    }

    public void registrar(Repostaje r){
        numeroRepostajes++;
        litrosTotales+=r.getLitros();
        gastoTotal+=r.getImporte();

    }
    public int getPuntos(){
        return (int)(gastoTotal/10);

    }
}
