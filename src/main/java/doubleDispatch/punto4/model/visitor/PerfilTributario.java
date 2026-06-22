package doubleDispatch.punto4.model.visitor;
import doubleDispatch.punto4.model.concreteElement.*;

public interface PerfilTributario {
    float visitarImpuesto(ProductoFisico item);
    float visitarImpuesto(ServicioDigital item);
    float visitarEnvio(ProductoFisico item);
    float visitarEnvio(ServicioDigital item);
}