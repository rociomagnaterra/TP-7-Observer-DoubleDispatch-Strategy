package doubleDispatch.punto1.model.objectStructure;
import doubleDispatch.punto1.model.abstractElement.Opcion;
import doubleDispatch.punto1.model.concreteElement.*;
import doubleDispatch.punto1.model.dispatchLogic.Arbitro;
import java.util.*;

public class Juego {
    private Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            Opcion usuario = elegirElemento();
            if (usuario == null) { continue; }
            Opcion cpu = generarOpcionCpu();

            System.out.println("Resultado: " + new Arbitro().decidir(usuario, cpu));
            System.out.println("¿Continuar? s/n");
            continuar = scanner.nextLine().toLowerCase().startsWith("s");
        }
    }

    private Opcion elegirElemento() {
        System.out.println("Elige: piedra, papel o tijera");
        return crearOpcion(scanner.nextLine().toLowerCase());
    }

    private Opcion generarOpcionCpu() {
        String[] ops = {"piedra", "papel", "tijera"};
        return crearOpcion(ops[new Random().nextInt(3)]);
    }

    private Opcion crearOpcion(String s) {
        return switch (s) {
            case "piedra" -> new Piedra();
            case "papel" -> new Papel();
            case "tijera" -> new Tijera();
            default -> null;
        };
    }
}