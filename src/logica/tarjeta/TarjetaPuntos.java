package logica.tarjeta;

import java.util.ArrayList;

public class TarjetaPuntos {
    public static void main(String[] args) {
        String[] lineas = {
                "Laura;40;1.60",
                "Pedro;55;1.55",
                "Laura;30;1.62",
                "Sergio;70;1.58",
                "Pedro;20;1.60",
                "Laura;65;1.70",
                "Sergio;45;1.55",
                ";30;1.60",
                "Pedro;-10;1.60",
                "Laura;200;1.60",
                "Sergio;40;9.99",
                "Pedro;35;abc"
        };

        ArrayList<Repostaje>repostajesCiertos=new ArrayList<>();
        ArrayList<String> repostajesRotos =new ArrayList<>();

        for (String linea:lineas){
            try {
                String[]partes=linea.split(";");
                String nombre=partes[0];
                double litros=Double.parseDouble(partes[1]);
                double precioLitro=Double.parseDouble(partes[2]);

                Repostaje resp = new Repostaje(nombre,litros,precioLitro);
                repostajesCiertos.add(resp);
            }catch (NumberFormatException e){
                repostajesRotos.add(linea+" -> Los litros y el precio deben de ser numeros");
            }catch (IllegalArgumentException e){
                repostajesRotos.add(linea+" -> "+e.getMessage());
            }
        }
        ServicioTarjeta servicio=new ServicioTarjeta();
        servicio.procesar(repostajesCiertos);


        for(Repostaje r:servicio.getRepostajeAviso()){
            System.out.println("Revisar : "+r.getCliente()+" ha repostado " +String.format("%.2f",r.getImporte())+"€");
        }

        ArrayList<ResumenCliente>ranking=servicio.getRanking();
        for (int i=0;i<ranking.size();i++){
            ResumenCliente r=ranking.get(i);
            System.out.println((i+1)+". "+r.getNombreC()+ " -> "+r.getNumeroRepostajes()+" repostajes, "
            +String.format("%.1f",r.getLitrosTotales())+" L, "+String.format("%.2f",r.getGastoTotal())+"€, "+r.getPuntos()+" puntos.");
        }

        for(String rotos:repostajesRotos){
            System.out.println("Línea rota: "+rotos);
        }
    }
}
