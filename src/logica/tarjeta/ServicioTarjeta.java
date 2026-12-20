package logica.tarjeta;

import java.util.ArrayList;
import java.util.HashMap;

public class ServicioTarjeta {
    private final HashMap<String,ResumenCliente>mapa=new HashMap<>();
    private final ArrayList<Repostaje>repostajesAvisos=new ArrayList<>();

    public void procesar (ArrayList<Repostaje>repostajes){
        for(Repostaje rep:repostajes){
            String c=rep.getCliente();
            if(!mapa.containsKey(c)){
                mapa.put(c,new ResumenCliente(c));
            }
            mapa.get(c).registrar(rep);

            if(rep.getImporte()>100){
                repostajesAvisos.add(rep);
            }
        }
    }

    public ArrayList<Repostaje> getRepostajeAviso() {
        return repostajesAvisos;
    }
    public ArrayList<ResumenCliente>getRanking(){
        ArrayList<ResumenCliente>lista=new ArrayList<>(mapa.values());
        lista.sort((a, b) -> Double.compare(b.getGastoTotal(), a.getGastoTotal()));
        return lista;
    }
}
