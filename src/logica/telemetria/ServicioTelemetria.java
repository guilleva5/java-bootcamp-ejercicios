package logica.telemetria;

import java.util.ArrayList;
import java.util.HashMap;

public class ServicioTelemetria {
    private final HashMap<String,ResumenDeposito>mapa=new HashMap<>();
    private final ArrayList<Lectura>lecturasAlerta=new ArrayList<>();

    public void procesar(ArrayList<Lectura>lecturas){
        for(Lectura l:lecturas){
            String d=l.getDeposito();
            if(!mapa.containsKey(d)){
                mapa.put(d,new ResumenDeposito(d));
            }
            mapa.get(d).registrar(l);

            if(l.getLitros()<1000){
                lecturasAlerta.add(l);

            }
        }

    }
    public ArrayList<ResumenDeposito> getResumenes(){
        return  new ArrayList<>(mapa.values());
    }

    public ArrayList<Lectura>getLecturasAlerta(){
        return lecturasAlerta;
    }

    public ResumenDeposito getDepositoMasBajo(){
        ResumenDeposito depositoMasBajo=null;
        for (ResumenDeposito r:mapa.values()){
            if(depositoMasBajo ==null || depositoMasBajo.getMinimo()>r.getMinimo()){
                depositoMasBajo=r;
            }
        }
        return depositoMasBajo;
    }
}
