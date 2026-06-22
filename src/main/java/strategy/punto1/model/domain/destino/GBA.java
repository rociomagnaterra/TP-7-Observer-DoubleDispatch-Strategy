package strategy.punto1.model.domain.destino;

public class GBA implements Destino {
    @Override
    public float costoBase() {
        return 1500f; //Monto fijo para gba
    }

    @Override
    public String getNombre() {
        return "Gran Buenos Aires";
    }
}
