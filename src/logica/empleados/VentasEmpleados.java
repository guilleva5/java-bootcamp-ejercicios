package logica.empleados;

import java.util.ArrayList;

public class VentasEmpleados {
    public static void main(String[] args) {
            String[] lineas = {
                    "Ana;Tarjeta;45.50",
                    "Luis;Efectivo;30.00",
                    "Ana;Tarjeta;160.00",
                    "Marta;Tarjeta;75.20",
                    "Luis;Tarjeta;20.00",
                    "Ana;Efectivo;15.00",
                    "Marta;Efectivo;180.00",
                    "Luis;Tarjeta;60.00",
                    "Marta;Tarjeta;40.80",
                    "Pedro;Efectivo;50.00",
                    "Ana;Tarjeta;-50",
                    ";Efectivo;20",
                    "Luis;Tarjeta;abc"
            };
            ArrayList<Venta>buenas=new ArrayList<>();
            ArrayList<String>malas=new ArrayList<>();
            for (String linea :lineas){
                try {
                    String[] partes = linea.split(";");
                    String nombre = partes[0];
                    String metodoPago = partes[1];
                    double importe = Double.parseDouble(partes[2]);

                    Venta v = new Venta(nombre, metodoPago, importe);
                    buenas.add(v);
                } catch (NumberFormatException e){
                    malas.add(linea + " → El importe no es un número");

                } catch(IllegalArgumentException e){
                    malas.add(linea + "-> "+e.getMessage());
                }
            }


            ServicioVentas servicio = new ServicioVentas();
            servicio.procesar(buenas);
            for (Venta v: servicio.getVentasArevisar()){
                System.out.println("Revisar: "+ v.getEmpleado()+ " ha cobrado: "+v.getImporte()+" €");
            }



            for (ResumenEmpleado r : servicio.getResumenes()) {
                System.out.println(r.getNombre() + " -> " + r.getNumVentas()
                        + " ventas, total " + String.format("%.2f", r.getVentaTotalEmpleado()) + " €, mayor "
                        + String.format("%.2f", r.getVentaMayor()) + " €" + " media " + String.format("%.2f", r.getMedia()) + " € , "
                        + "ventas con tarjeta : " + r.getVentasTarjeta());
            }
            ResumenEmpleado mejorEmpleado=servicio.getMejorEmpleado();
            if (mejorEmpleado != null) {
                System.out.println("Mas ventas : " + mejorEmpleado.getNombre() + " con " + String.format("%.2f",mejorEmpleado.getVentaTotalEmpleado())
                        + " €");
            } else {
                System.out.println("No hay ventas");
            }


            for (String mala:malas){
                System.out.println("Línea rota : "+mala);
            }


    }


}
