package strategy.punto1.model.strategy;

import strategy.punto1.model.domain.destino.Destino;

public interface EnviarStrategy {
    float calcularCosto(Destino destino, float pesoTotal);
}
