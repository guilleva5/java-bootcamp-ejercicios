package logica.telemetria;

import java.util.ArrayList;

public class Telemetria {
    public static void main(String[] args) {
        String[] lineas = {
                "D1;6;8500",
                "D2;6;4200",
                "D3;6;1800",
                "D1;10;7300",
                "D2;10;3100",
                "D3;10;900",
                "D1;14;6100",
                "D2;14;2500",
                "D3;14;400",
                "D1;18;4800",
                "D4;18;-200",
                ";18;3000",
                "D2;25;2000",
                "D3;22;abc",
                "D2;22;1900"
        };

        ArrayList<Lectura>lecturasCorrectas=new ArrayList<>();
        ArrayList<String> lecturasRotas =new ArrayList<>();

        for(String linea:lineas){
            try {
                String []partes=linea.split(";");
                String nombre= partes[0];
                int hora=Integer.parseInt(partes[1]);
                int litros=Integer.parseInt(partes[2]);

                Lectura lec=new Lectura(nombre,hora,litros);
                lecturasCorrectas.add(lec);

            }catch (NumberFormatException e){
                lecturasRotas.add(linea + " -> Los litros y las horas debe ser numeros");
            }catch (IllegalArgumentException e){
                lecturasRotas.add(linea+" -> "+e.getMessage());
            }
        }

        ServicioTelemetria servicio=new ServicioTelemetria();
        servicio.procesar(lecturasCorrectas);

        for(Lectura l :servicio.getLecturasAlerta()){
            System.out.println("Alerta: "+l.getDeposito()+" a las "+l.getHora()+"h solo tiene "+l.getLitros()+" litros");
        }

        for (ResumenDeposito res: servicio.getResumenes()){
            System.out.println(res.getNombreDeposito()+" "+res.getNumeroLecturas()+" lecturas , máximo "
            +res.getMaximo()+" ,mínimo "+res.getMinimo()+" media "
            +String.format("%.2f",res.getMedia()));

        }

        ResumenDeposito depositoMasBajo=servicio.getDepositoMasBajo();
        if(depositoMasBajo !=null){
            System.out.println("Deposito mas bajo : "+depositoMasBajo.getNombreDeposito()+" con "+depositoMasBajo.getMinimo()
            +" litros");
        }else{
            System.out.println("No hay lecturas");
        }

        for (String rota : lecturasRotas){
            System.out.println("Linea rota : "+rota);

        }
    }
}
