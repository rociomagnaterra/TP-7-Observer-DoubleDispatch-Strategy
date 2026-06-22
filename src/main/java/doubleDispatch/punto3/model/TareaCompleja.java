package doubleDispatch.punto3.model;
import java.util.ArrayList;
import java.util.List;

public abstract class TareaCompleja implements ItemDeProyecto {
    private List<ItemDeProyecto> items = new ArrayList<>();
    private int horasEstimadas;

    public TareaCompleja(int horasEstimadas) {
        this.horasEstimadas = horasEstimadas;
    }

    public void agregarItem(ItemDeProyecto item) {
        if (item.validarEn(this)) {
            this.items.add(item);
        } else {
            throw new RuntimeException(getErrorMessage());
        }
    }

    @Override
    public int horasTotales() {
        return horasEstimadas + items.stream().mapToInt(ItemDeProyecto::horasTotales).sum();
    }

    public boolean acepta(Tarea t) {
        return false;
    }
    public boolean acepta(Spike s) {
        return false;
    }
    public boolean acepta(Epica e) {
        return false;
    }
    public boolean acepta(HistoriaUsuario h) {
        return false;
    }

    protected abstract String getErrorMessage();
}