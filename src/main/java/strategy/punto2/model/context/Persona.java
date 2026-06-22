package strategy.punto2.model.context;

import strategy.punto2.model.strategy.IFormateadorFecha;

import java.time.LocalDate;

public class Persona {
    private LocalDate fechaNacimiento;
    private IFormateadorFecha formateador;

    public Persona(LocalDate fechaNacimiento, IFormateadorFecha formateador) {
        this.fechaNacimiento = fechaNacimiento;
        this.formateador = formateador;
    }

    // Permitimos cambiar el formato en cualquier momento
    public void setFormateador(IFormateadorFecha formateador) {
        this.formateador = formateador;
    }

    public String obtenerFechaNacimiento() {
        return formateador.formatear(fechaNacimiento);
    }
}