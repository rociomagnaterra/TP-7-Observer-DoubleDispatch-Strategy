package strategy.punto2.model.concreteStrategy;
import strategy.punto2.model.strategy.IFormateadorFecha;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormatoCorto implements IFormateadorFecha {
    @Override
    public String formatear(LocalDate fecha) {
        return fecha.format(DateTimeFormatter.ofPattern("d-MM-yyyy"));
    }
}
