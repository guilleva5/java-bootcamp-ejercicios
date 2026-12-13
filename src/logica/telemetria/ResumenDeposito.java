package logica.telemetria;

public class ResumenDeposito {
    private final String nombreDeposito;
    private int numeroLecturas;
    private int maximo;
    private int minimo;
    private int totalLitros;

    public ResumenDeposito(String nombreDeposito) {
        this.nombreDeposito = nombreDeposito;
    }

    public String getNombreDeposito() {
        return nombreDeposito;
    }

    public int getNumeroLecturas() {
        return numeroLecturas;
    }

    public int getMaximo() {
        return maximo;
    }

    public int getMinimo() {
        return minimo;
    }


    public void registrar(Lectura lectura){
        if(numeroLecturas==0){
            maximo=lectura.getLitros();
        } else if (lectura.getLitros()>maximo) {
            maximo=lectura.getLitros();
        }
        if(numeroLecturas==0){
            minimo=lectura.getLitros();
        } else if (lectura.getLitros()<minimo) {
            minimo=lectura.getLitros();
        }
        numeroLecturas++;
        totalLitros+=lectura.getLitros();

    }
    public double getMedia(){
        if(numeroLecturas==0){
            return 0;
        }else{
            return (double) totalLitros/numeroLecturas;
        }

    }
}
