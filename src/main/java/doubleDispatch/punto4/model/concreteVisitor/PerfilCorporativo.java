package doubleDispatch.punto4.model.concreteVisitor;
import doubleDispatch.punto4.model.concreteElement.*;
import doubleDispatch.punto4.model.visitor.PerfilTributario;

public class PerfilCorporativo implements PerfilTributario {

    @Override
    public float visitarImpuesto(ProductoFisico i) {
        return i.getPrecioBase() * i.getIva();
    }

    @Override
    public float visitarImpuesto(ServicioDigital i) {
        return 0;
    }

    @Override
    public float visitarEnvio(ProductoFisico i) {
        return (i.getPrecioBase() * i.getPeso()) * 0.5f;
    }

    @Override

    public float visitarEnvio(ServicioDigital i) {
        return 0;

    }
}