package doubleDispatch.punto3.model;


public class Epica extends TareaCompleja {
    public Epica(int horasEstimadas) {
        super(horasEstimadas);
    }

    @Override
    public boolean validarEn(TareaCompleja c) {
        return c.acepta(this);
    }

    @Override
    // Solo Spikes en Epica
    public boolean acepta(Spike s) {
        return true;
    }

    @Override
    protected String getErrorMessage() {
        return "Solo spikes se permiten en una epica";
    }
}