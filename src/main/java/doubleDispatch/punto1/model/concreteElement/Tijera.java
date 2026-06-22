package doubleDispatch.punto1.model.concreteElement;
import doubleDispatch.punto1.model.abstractElement.Opcion;

public class Tijera extends Opcion {
    @Override public boolean ganaA(Opcion o) {
        return o.esVencidaPorTijera();
    }
    @Override public boolean esVencidaPorPiedra() {
        return true;
    }
    @Override public boolean esVencidaPorPapel() {
        return false;
    }
    @Override public boolean esVencidaPorTijera() {
        return false;
    }
}