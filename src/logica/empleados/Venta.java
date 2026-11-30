package logica.empleados;

public class Venta {
    String empleado;
    String metodoPago;
    double importe;

    public Venta(String empleado, String metodoPago, double importe) {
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
