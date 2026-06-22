package doubleDispatch.punto4.main;
import doubleDispatch.punto4.model.objectStructure.Carrito;
import doubleDispatch.punto4.model.concreteElement.ProductoFisico;
import doubleDispatch.punto4.model.concreteVisitor.PerfilRegular;

public class Main {
    public static void main(String[] args) {
        Carrito miCarrito = new Carrito(new PerfilRegular());
        miCarrito.add(new ProductoFisico(100f, 2));
        System.out.println("Total: " + miCarrito.calcularTotal());
    }
}