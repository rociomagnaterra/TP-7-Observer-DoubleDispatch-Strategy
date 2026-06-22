package strategy.punto1.model.domain.destino;

public class Interior implements Destino {
    private final String ciudad;
    public Interior(String ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public float costoBase() {
        return 3000f; //Monto fijo par cualquier lugar
    }

    @Override
    public String getNombre() {
        return this.ciudad;
    }
}