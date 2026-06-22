package doubleDispatch.punto3.model;

public class Tarea implements ItemDeProyecto {
    private int horasEstimadas;
    public Tarea(int h) {
        this.horasEstimadas = h;
    }

    @Override
    public int horasTotales() {
        return horasEstimadas;
    }

    @Override
    public boolean validarEn(TareaCompleja c) {
        return c.acepta(this);

    }
}
