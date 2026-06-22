package doubleDispatch.punto1.model.abstractElement;

public abstract class Opcion {
    public abstract boolean ganaA(Opcion o);
    public abstract boolean esVencidaPorPiedra();
    public abstract boolean esVencidaPorPapel();
    public abstract boolean esVencidaPorTijera();
}
