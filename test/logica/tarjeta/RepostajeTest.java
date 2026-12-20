package logica.tarjeta;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepostajeTest {
    @Test
    void importeEsLitrosPorPrecio() {
        Repostaje r = new Repostaje("Laura", 40, 1.60);
        assertEquals(64.0, r.getImporte(), 0.001);
    }

    @Test
    void litrosNegativosHacenGritar() {
        assertThrows(IllegalArgumentException.class, () -> new Repostaje("Pedro", -10, 1.60));
    }

    @Test
    void campoVacioHacenGritar() {
        assertThrows(IllegalArgumentException.class,
                () -> new Repostaje("", 100, 1.89));
    }

    @Test
    void clienteNullHaceGritar() {
        assertThrows(IllegalArgumentException.class,
                () -> new Repostaje(null, 87, 1.63));
    }

    @Test
    void repostaje200HaceGritar() {
        assertThrows(IllegalArgumentException.class,
                () -> new Repostaje("Framn", 200, 1.33));

    }

    @Test
    void precioMayorHaceGritar() {
        assertThrows(IllegalArgumentException.class,
                () -> new Repostaje("Khan", 56, 9.99));

    }

    @Test
    void rangoLitrosHacenGritar(){
        assertDoesNotThrow(()->new Repostaje("Pedro",1,1.8));
    }
}