package doubleDispatchTest.punto3;

import doubleDispatch.punto3.model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProyectoTest {

    @Test
    public void testCostoTotalJerarquia() {
        Epica epica = new Epica(100);
        epica.agregarItem(new Spike(20));
        epica.agregarItem(new Spike(30));
        assertEquals(150, epica.horasTotales(), "El cálculo de horas de la épica es incorrecto");
    }

    @Test
    public void testValidacionDeItemsEnEpica() {
        Epica epica = new Epica(100);
        assertDoesNotThrow(() -> epica.agregarItem(new Spike(10)));
        assertThrows(RuntimeException.class, () -> epica.agregarItem(new Tarea(10)));
        assertThrows(RuntimeException.class, () -> epica.agregarItem(new HistoriaUsuario(10)));
    }

    @Test
    public void testValidacionDeItemsEnHistoria() {
        HistoriaUsuario hu = new HistoriaUsuario(50);
        assertDoesNotThrow(() -> hu.agregarItem(new Tarea(10)));
        assertThrows(RuntimeException.class, () -> hu.agregarItem(new Spike(10)));
        assertThrows(RuntimeException.class, () -> hu.agregarItem(new Epica(10)));
    }

    @Test
    public void testItemsSimples() {
        Tarea tarea = new Tarea(8);
        Spike spike = new Spike(4);
        assertEquals(8, tarea.horasTotales());
        assertEquals(4, spike.horasTotales());
    }
}