package logica.empleados;

import java.util.HashMap;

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
