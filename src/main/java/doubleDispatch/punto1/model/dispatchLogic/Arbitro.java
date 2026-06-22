package doubleDispatch.punto1.model.dispatchLogic;
import doubleDispatch.punto1.model.abstractElement.Opcion;

public class Arbitro {
    public String decidir(Opcion jugador, Opcion cpu) {
        if (jugador.getClass() == cpu.getClass()) return "Empate técnico.";
        return jugador.ganaA(cpu) ? "Victoria del usuario." : "Derrota del usuario.";
    }
}