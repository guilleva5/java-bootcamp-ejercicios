package logica.empleados;

import java.util.HashMap;

class Venta {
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

class ResumenEmpleado {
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

public class VentasEmpleados {
    public static void main(String[] args) {
        Venta[] ventas = {
                new Venta("Ana", "Tarjeta", 45.50),
                new Venta("Luis", "Efectivo", 30.00),
                new Venta("Ana", "Tarjeta", 160.00),
                new Venta("Marta", "Tarjeta", 75.20),
                new Venta("Luis", "Tarjeta", 20.00),
                new Venta("Ana", "Efectivo", 15.00),
                new Venta("Marta", "Efectivo", 180.00),
                new Venta("Luis", "Tarjeta", 60.00),
                new Venta("Marta", "Tarjeta", 40.80),
                new Venta("Pedro", "Efectivo", 50.00)
        };

        HashMap<String, ResumenEmpleado> mapa = new HashMap<>();

        for (Venta v : ventas) {
            String e = v.getEmpleado();
            if (!mapa.containsKey(e)) {
                mapa.put(e, new ResumenEmpleado(e));
            }
            mapa.get(e).registrar(v);
            if (v.getImporte() > 150) {
                System.out.println("Revisar : " + v.getEmpleado() + " ha cobrado " + v.getImporte() + " €");
            }
        }
        for (ResumenEmpleado r : mapa.values()) {
            System.out.println(r.getNombre() + " -> " + r.getNumVentas()
                    + " ventas, total " + String.format("%.2f", r.getVentaTotalEmpleado()) + " €, mayor "
                    + String.format("%.2f", r.getVentaMayor()) + " €" + " media " + String.format("%.2f", r.getMedia()) + " € , "
                    + "ventas con tarjeta : " + r.getVentasTarjeta());
        }

        ResumenEmpleado mejorEmpleado = null;
        for (ResumenEmpleado res : mapa.values()) {
            if (mejorEmpleado == null || mejorEmpleado.getVentaTotalEmpleado() < res.getVentaTotalEmpleado()) {
                mejorEmpleado = res;
            }
        }

        if (mejorEmpleado != null) {
            System.out.println("Mas ventas : " + mejorEmpleado.getNombre() + " con " + mejorEmpleado.getVentaTotalEmpleado()
                    + " €");
        } else {
            System.out.println("No hay ventas");
        }

    }

}
