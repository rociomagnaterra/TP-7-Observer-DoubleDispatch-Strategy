package doubleDispatch.punto3.model;

public class HistoriaUsuario extends TareaCompleja {
    public HistoriaUsuario(int horasEstimadas) {
        super(horasEstimadas);
    }

    @Override
    public boolean validarEn(TareaCompleja c) {
        return c.acepta(this);
    }

    @Override
    public boolean acepta(Tarea t) {
        return true;
    } // Solo Tareas en Historia

    @Override
    protected String getErrorMessage() {
        return "Solo tareas de desarrollo se permiten en una historia";
    }
}