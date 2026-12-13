package logica.telemetria;

public class Lectura {
    private final String deposito;
    private final int hora;
    private final int litros;

    public Lectura(String deposito, int hora, int litros) {
        if (hora <0 || hora>23){
            throw new IllegalArgumentException("La hora debe de ser entre 0 y 23");
        }
        if(deposito==null || deposito.isBlank()){
            throw new IllegalArgumentException("El deposito no puede estar vacio");
        }
        if(litros<0 || litros>10000){
            throw new IllegalArgumentException("Los litros deben estar entre 0 y 10000");
        }
        this.deposito = deposito;
        this.hora = hora;
        this.litros = litros;
    }

    public String getDeposito() {
        return deposito;
    }

    public int getHora() {
        return hora;
    }

    public int getLitros() {
        return litros;
    }
}
