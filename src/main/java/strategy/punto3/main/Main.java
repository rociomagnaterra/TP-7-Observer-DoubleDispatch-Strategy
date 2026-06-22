package strategy.punto3.main;

import strategy.punto3.model.concreteStrategy.Alimento;
import strategy.punto3.model.concreteStrategy.Libro;
import strategy.punto3.model.concreteStrategy.Medicina;
import strategy.punto3.model.concreteStrategy.Otro;
import strategy.punto3.model.context.Producto;

public class Main {
    public static void main(String[] args) {
        var p1 = new Producto(30, new Libro());
        var p2 = new Producto(330, new Medicina());
        var p3 = new Producto(130, new Alimento());
        var p4 = new Producto(130, new Otro());

        System.out.println("Precio final Libro (30): " + p1.precioFinal());
        System.out.println("Precio final Medicina (330): " + p2.precioFinal());
        System.out.println("Precio final Alimento (130): " + p3.precioFinal());
        System.out.println("Precio final Otro (130): " + p4.precioFinal());
    }
}
