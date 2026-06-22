package doubleDispatch.punto1.model.concreteElement;
import doubleDispatch.punto1.model.abstractElement.Opcion;

public class Piedra extends Opcion {
    @Override public boolean ganaA(Opcion o) {
        return o.esVencidaPorPiedra();
    }
    @Override public boolean esVencidaPorPiedra() {
        return false;
    }
    @Override public boolean esVencidaPorPapel() {
        return true;
    }
    @Override public boolean esVencidaPorTijera() {
        return false;
    }
}