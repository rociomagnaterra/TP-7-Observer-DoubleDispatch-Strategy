package doubleDispatch.punto4.model.element;

import doubleDispatch.punto4.model.visitor.PerfilTributario;

public interface ItemVenta {
    float getPrecioBase();
    float aceptarCostoEnvio(PerfilTributario perfil);
    float aceptarImpuesto(PerfilTributario perfil);
}
