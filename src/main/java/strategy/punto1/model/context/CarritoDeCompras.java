package strategy.punto1.model.context;

import strategy.punto1.model.domain.Producto;
import strategy.punto1.model.domain.destino.Destino;
import strategy.punto1.model.strategy.EnviarStrategy;

import java.util.ArrayList;
import java.util.List;

public class CarritoDeCompras {
    private final List<Producto> productos;

    public CarritoDeCompras() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }

    public float calcularCostoTotal(EnviarStrategy estrategia, Destino destino) {
        float total = (float) productos.stream().mapToDouble(Producto::precio).sum();
        float peso = (float) productos.stream().mapToDouble(Producto::peso).sum();
        return total + estrategia.calcularCosto(destino, peso);
    }
}

