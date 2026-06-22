package doubleDispatch.punto4.model.concreteElement;
import doubleDispatch.punto4.model.element.ItemVenta;
import doubleDispatch.punto4.model.visitor.PerfilTributario;

public class ProductoFisico implements ItemVenta {
    private float precio, iva;
    private int peso;
    public ProductoFisico(float p, int peso) {
        this.precio = p; this.peso = peso;
        this.iva = 0.21f;
    }

    public float getPrecioBase() {
        return precio;
    }
    public float getIva() {
        return iva;
    }
    public int getPeso() {
        return peso;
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