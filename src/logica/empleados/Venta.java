package logica.empleados;

public class Venta {
    String empleado;
    String metodoPago;
    double importe;

    public Venta(String empleado, String metodoPago, double importe) {
        if(importe<=0){
            throw new IllegalArgumentException("El importe debe ser mayor que 0");
        }
        if(empleado==null || empleado.isBlank()){
            throw new IllegalArgumentException("El nombre del empleado no puede estar vacio");
        }
        this.empleado = empleado;
        this.metodoPago = metodoPago;
        this.importe = importe;
    }

    public String getEmpleado() {
        return empleado;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public double getImporte() {
        return importe;
    }
}
