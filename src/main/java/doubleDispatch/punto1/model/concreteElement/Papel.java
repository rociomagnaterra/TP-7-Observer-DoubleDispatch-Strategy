package doubleDispatch.punto1.model.concreteElement;
import doubleDispatch.punto1.model.abstractElement.Opcion;

public class Papel extends Opcion {
    @Override public boolean ganaA(Opcion o) {
        return o.esVencidaPorPapel();
    }
    @Override public boolean esVencidaPorPiedra() {
        return false;
    }
    @Override public boolean esVencidaPorPapel() {
        return false;
    }
    @Override public boolean esVencidaPorTijera() {
        return true;
    }
}