package strategy.punto1.model.concreteStrategy;
import strategy.punto1.model.domain.destino.Destino;
import strategy.punto1.model.strategy.EnviarStrategy;

public class ColectivosSur implements EnviarStrategy {
    @Override
    public float calcularCosto(Destino destino, float pesoTotal) {
        float costo = destino.costoBase();
        if (pesoTotal > 30) return costo + 2000;
        if (pesoTotal > 5) return costo + 500;
        return costo;
    }
}