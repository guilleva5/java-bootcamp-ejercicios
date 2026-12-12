package logica.empleados;
import java.util.ArrayList;
import java.util.HashMap;



public class ServicioVentas {

    private final HashMap<String, ResumenEmpleado> mapa = new HashMap<>();
    private final ArrayList<Venta>ventasARevisar=new ArrayList<>();


    public void procesar(ArrayList<Venta>ventas) {
        for (Venta v : ventas) {
            String e = v.getEmpleado();
            if (!mapa.containsKey(e)) {
                mapa.put(e, new ResumenEmpleado(e));
            }
            mapa.get(e).registrar(v);
            if (v.getImporte() > 150) {
                ventasARevisar.add(v);


            }
        }
    }
    public ArrayList<ResumenEmpleado> getResumenes() {
        return new ArrayList<>(mapa.values());
    }
    public ResumenEmpleado getMejorEmpleado(){
        ResumenEmpleado mejorEmpleado = null;
        for (ResumenEmpleado res : mapa.values()) {
            if (mejorEmpleado == null || mejorEmpleado.getVentaTotalEmpleado() < res.getVentaTotalEmpleado()) {
                mejorEmpleado = res;
            }
        }
        return mejorEmpleado;
    }

    public ArrayList<Venta> getVentasArevisar() {
        return ventasARevisar;
    }
}
