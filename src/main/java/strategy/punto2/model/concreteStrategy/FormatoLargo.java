package com.sistema.fechas.estrategias;

import strategy.punto2.model.strategy.IFormateadorFecha;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatoLargo implements IFormateadorFecha {
    @Override
    public String formatear(LocalDate fecha) {
        // "d 'de' MMMM 'de' yyyy" es el patrón estándar para el formato pedido
        return fecha.format(DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", new Locale("es", "ES")));
    }
}