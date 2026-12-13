package logica.empleados;

public class ResumenEmpleado {
    private final String nombre;
    private int numVentas = 0;
    private double ventaMayor = 0;
    private double ventaTotalEmpleado = 0;
    private int ventasTarjeta;

    public ResumenEmpleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumVentas() {
        return numVentas;
    }

    public double getVentaMayor() {
        return ventaMayor;
    }

    public double getVentaTotalEmpleado() {
        return ventaTotalEmpleado;
    }

    public int getVentasTarjeta() {
        return ventasTarjeta;
    }
    public void registrar(Venta v) {
        if (numVentas == 0) {
            ventaMayor = v.getImporte();
        } else if (v.getImporte() > ventaMayor) {
            ventaMayor = v.getImporte();
        }
        numVentas++;
        ventaTotalEmpleado = ventaTotalEmpleado + v.getImporte();
        if (v.getMetodoPago().equalsIgnoreCase("Tarjeta")) {
            ventasTarjeta++;
        }

    }

    public double getMedia() {
        if (numVentas == 0) {
            return 0;
        } else {
            return ventaTotalEmpleado / numVentas;
        }

    }

}

