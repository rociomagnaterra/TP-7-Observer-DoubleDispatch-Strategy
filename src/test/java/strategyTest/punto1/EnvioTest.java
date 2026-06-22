package strategyTest.punto1;

import org.junit.jupiter.api.Test;
import strategy.punto1.model.concreteStrategy.ColectivosSur;
import strategy.punto1.model.concreteStrategy.CorreoArgentino;
import strategy.punto1.model.context.CarritoDeCompras;
import strategy.punto1.model.domain.Producto;
import strategy.punto1.model.domain.destino.Capital;
import strategy.punto1.model.domain.destino.Interior;
import strategy.punto1.model.infrastructure.MockServicioDistancia;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnvioTest {

    @Test
    public void testArmarComputadora() {
        var carrito = new CarritoDeCompras();
        carrito.agregarProducto(new Producto("GPU", 50000, 2));
        carrito.agregarProducto(new Producto("Procesador", 30000, 1));
        carrito.agregarProducto(new Producto("Fuente de poder", 20000, 2));
        carrito.agregarProducto(new Producto("Motherboard", 15000, 1));
        carrito.agregarProducto(new Producto("RAM 16GB", 10000, 0.5f));
        carrito.agregarProducto(new Producto("Gabinete", 12000, 5));
        var strategy = new ColectivosSur();
        var costoTotal = carrito.calcularCostoTotal(strategy, new Capital());
        assertEquals(138500, costoTotal);
    }

    @Test
    public void testArmarRackServidores() {
        var carrito = new CarritoDeCompras();
        carrito.agregarProducto(new Producto("Rack 42U", 100000, 80));
        carrito.agregarProducto(new Producto("Servidor Dell PowerEdge", 500000, 20));
        carrito.agregarProducto(new Producto("Switch 48 ports", 150000, 10));
        carrito.agregarProducto(new Producto("UPS 3kVA", 250000, 50));

        var strategy = new CorreoArgentino(new MockServicioDistancia());

        var costoTotal = carrito.calcularCostoTotal(strategy, new Interior("Viedma"));
        assertEquals(1005800, costoTotal);
    }
}
