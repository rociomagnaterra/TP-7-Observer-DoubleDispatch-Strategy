package strategy.punto1.model.domain.destino;


public class Capital implements Destino {
    @Override public float costoBase() {
        return 1000;
    }

    @Override
    public String getNombre() {
        return "Capital Federal";
    }

}
