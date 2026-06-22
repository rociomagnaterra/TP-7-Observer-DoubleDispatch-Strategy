package strategy.punto2.main;
import com.sistema.fechas.estrategias.FormatoLargo;
import strategy.punto2.model.concreteStrategy.FormatoCorto;
import strategy.punto2.model.context.Persona;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        var p1 = new Persona(LocalDate.of(1986, 6, 3), new FormatoCorto());
        var p2 = new Persona(LocalDate.of(1986, 6, 3), new FormatoLargo());
        System.out.println("Formato Corto: " + p1.obtenerFechaNacimiento());
        System.out.println("Formato Largo: " + p2.obtenerFechaNacimiento());
    }
}
