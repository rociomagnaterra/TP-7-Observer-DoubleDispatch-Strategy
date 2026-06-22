package doubleDispatchTest.punto1;
import doubleDispatch.punto1.model.abstractElement.Opcion; // Cambiado a Opcion
import doubleDispatch.punto1.model.concreteElement.Papel;
import doubleDispatch.punto1.model.concreteElement.Piedra;
import doubleDispatch.punto1.model.concreteElement.Tijera;
import doubleDispatch.punto1.model.dispatchLogic.Arbitro; // Cambiado a Arbitro
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JugadaTest {
    public static final Opcion TIJERA = new Tijera();
    public static final Opcion PIEDRA = new Piedra();
    public static final Opcion PAPEL = new Papel();
    private final Arbitro arbitro = new Arbitro();

    @Test
    void testPiedraLeGanaATijera() {
        String resultado = arbitro.decidir(PIEDRA, TIJERA);
        assertEquals("Victoria del usuario.", resultado);
    }

    @Test
    void testPiedraPierdeConPapel() {
        String resultado = arbitro.decidir(PIEDRA, PAPEL);
        assertEquals("Derrota del usuario.", resultado);
    }

    @Test
    void testPiedraEmpataConPiedra() {
        String resultado = arbitro.decidir(PIEDRA, PIEDRA);
        assertEquals("Empate técnico.", resultado);
    }

    @Test
    void testPapelEmpataConPapel() {
        String resultado = arbitro.decidir(PAPEL, PAPEL);
        assertEquals("Empate técnico.", resultado);
    }

    @Test
    void testPapelPierdeConTijera() {
        String resultado = arbitro.decidir(PAPEL, TIJERA);
        assertEquals("Derrota del usuario.", resultado);
    }

    @Test
    void testPapelLeGanaAPiedra() {
        String resultado = arbitro.decidir(PAPEL, PIEDRA);
        assertEquals("Victoria del usuario.", resultado);
    }

    @Test
    void testTijeraEmpataConTijera() {
        String resultado = arbitro.decidir(TIJERA, TIJERA);
        assertEquals("Empate técnico.", resultado);
    }

    @Test
    void testTijeraPierdeConPiedra() {
        String resultado = arbitro.decidir(TIJERA, PIEDRA);
        assertEquals("Derrota del usuario.", resultado);
    }

    @Test
    void testTijeraLeGanaAPapel() {
        String resultado = arbitro.decidir(TIJERA, PAPEL);
        assertEquals("Victoria del usuario.", resultado);
    }
}
