package doubleDispatch.punto4.model.concreteVisitor;
import doubleDispatch.punto4.model.concreteElement.*;
import doubleDispatch.punto4.model.visitor.PerfilTributario;

public class PerfilRegular implements PerfilTributario {

    @Override
    public float visitarImpuesto(ProductoFisico i) {
        return i.getPrecioBase() * i.getIva();
    }

    @Override public float visitarImpuesto(ServicioDigital i) {
        return i.getPrecioBase() * 0.10f;
    }

    @Override
    public float visitarEnvio(ProductoFisico i) {
        return i.getPrecioBase() * i.getPeso();
    }

    @Override public float visitarEnvio(ServicioDigital i) {
        return 0;
    }

}