package doubleDispatch.punto4.model.concreteElement;
import doubleDispatch.punto4.model.element.ItemVenta;
import doubleDispatch.punto4.model.visitor.PerfilTributario;

public class ServicioDigital implements ItemVenta {
    private float precio;
    public ServicioDigital(float p) {
        this.precio = p;
    }

    public float getPrecioBase() {
        return precio;
    }

    @Override
    public float aceptarCostoEnvio(PerfilTributario p) {
        return p.visitarEnvio(this);
    }

    @Override
    public float aceptarImpuesto(PerfilTributario p) {
        return p.visitarImpuesto(this);
    }
}