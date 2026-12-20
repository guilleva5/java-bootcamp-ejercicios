package logica.tarjeta;

public class Repostaje {
    private final String cliente;
    private final double litros;
    private final double precioLitro;

    public Repostaje(String cliente, double litros, double precioLitro) {
        if( cliente==null || cliente.isBlank()){
            throw new IllegalArgumentException("El cliente no puede estar vacio");
        }
        if(litros<1 || litros>150){
            throw new IllegalArgumentException("Los litros deben de estar entre 1 y 150 litros");
        }
        if(precioLitro<1 || precioLitro>3){
            throw new IllegalArgumentException("El precio debe de ser entre 1 y 3 €");
        }

        this.cliente = cliente;
        this.litros = litros;
        this.precioLitro = precioLitro;
    }

    public String getCliente() {
        return cliente;
    }

    public double getLitros() {
        return litros;
    }

    public double getImporte(){
        return litros*precioLitro;
    }
}
