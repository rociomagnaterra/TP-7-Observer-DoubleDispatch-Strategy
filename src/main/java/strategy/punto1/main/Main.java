package strategy.punto1.main;
import strategy.punto1.model.concreteStrategy.ColectivosSur;
import strategy.punto1.model.concreteStrategy.CorreoArgentino;
import strategy.punto1.model.context.CarritoDeCompras;
import strategy.punto1.model.domain.Producto;
import strategy.punto1.model.domain.destino.Capital;
import strategy.punto1.model.domain.destino.GBA;
import strategy.punto1.model.domain.destino.Interior;
import strategy.punto1.model.infrastructure.MockServicioDistancia;

public class Main {
    public static void main(String[] args) {
        var carrito = new CarritoDeCompras();
        carrito.agregarProducto(new Producto("Pantalla", 20000, 4));
        carrito.agregarProducto(new Producto("Teclado", 5000, 2)); // Total peso: 6kg

        var colectivos = new ColectivosSur();
        var gba = new GBA();
        var totalSur = carrito.calcularCostoTotal(colectivos, gba);
        System.out.println("Colectivos Sur (GBA, 6kg): " + (totalSur == 27000 ? "[SUCCESS]" : "[FAIL] (" + totalSur + ")"));

        var correo = new CorreoArgentino(new MockServicioDistancia());
        var rosario = new Interior("Rosario");
        var totalCorreo = carrito.calcularCostoTotal(correo, rosario);
        System.out.println("Correo Argentino (Rosario): " + (totalCorreo == 27300 ? "[SUCCESS]" : "[FAIL] (" + totalCorreo + ")"));

        var capital = new Capital();
        var totalCorreoCap = carrito.calcularCostoTotal(correo, capital);
        System.out.println("Correo Argentino (Capital): " + (totalCorreoCap == 25500 ? "[SUCCESS]" : "[FAIL] (" + totalCorreoCap + ")"));
    }
}
