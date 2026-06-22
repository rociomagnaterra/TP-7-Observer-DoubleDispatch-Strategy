package strategy.punto1.model.concreteStrategy;

import strategy.punto1.model.domain.destino.Destino;
import strategy.punto1.model.infrastructure.ServicioDistancia;
import strategy.punto1.model.strategy.EnviarStrategy;

public class CorreoArgentino implements EnviarStrategy {
    private final ServicioDistancia servicio;

    public CorreoArgentino(ServicioDistancia servicio) {
        this.servicio = servicio;
    }

    @Override
    public float calcularCosto(Destino destino, float pesoTotal) {
        if (destino.getNombre().equals("Capital Federal")) {
            return 500;
        }

        float km = servicio.distanciaDesdeCapital(destino.getNombre());
        return 800 + (5 * km);
    }
}
