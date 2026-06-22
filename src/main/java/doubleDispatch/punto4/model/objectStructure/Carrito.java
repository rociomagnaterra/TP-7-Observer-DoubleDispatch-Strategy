package doubleDispatch.punto4.model.objectStructure;
import doubleDispatch.punto4.model.element.ItemVenta;
import doubleDispatch.punto4.model.visitor.PerfilTributario;
import java.util.*;

public class Carrito {
    private PerfilTributario perfil;
    private List<ItemVenta> items = new ArrayList<>();

    public Carrito(PerfilTributario perfil) {
        this.perfil = perfil;
    }
    public void add(ItemVenta item) {
        items.add(item);
    }

    public float calcularTotal() {
        float total = 0;
        for (ItemVenta i : items) {
            total += i.getPrecioBase() + i.aceptarImpuesto(perfil) + i.aceptarCostoEnvio(perfil);
        }
        return total;
    }
}