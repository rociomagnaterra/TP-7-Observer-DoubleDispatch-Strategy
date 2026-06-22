package doubleDispatchTest.punto4;
import doubleDispatch.punto4.model.concreteElement.ProductoFisico;
import doubleDispatch.punto4.model.concreteElement.ServicioDigital;
import doubleDispatch.punto4.model.concreteVisitor.PerfilCorporativo;
import doubleDispatch.punto4.model.concreteVisitor.PerfilRegular;
import doubleDispatch.punto4.model.objectStructure.Carrito;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CarritoTest {

    @Test
    public void testClienteRegular() {
        var servicio = new ServicioDigital(100);
        var producto = new ProductoFisico(100, 15);
        var carrito = new Carrito(new PerfilRegular());
        carrito.add(servicio);
        carrito.add(producto);
        assertEquals(1731.0F, carrito.calcularTotal());
    }

    @Test
    public void testClienteCorporativo() {
        var servicio = new ServicioDigital(100);
        var producto = new ProductoFisico(100, 15);

        var carrito = new Carrito(new PerfilCorporativo());
        carrito.add(servicio);
        carrito.add(producto);
        assertEquals(971.0F, carrito.calcularTotal());
    }
}