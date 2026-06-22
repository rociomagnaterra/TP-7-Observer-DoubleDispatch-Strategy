package observer.punto1.model.concreteSubject;

import observer.punto1.service.ClimaOnline;
import observer.punto1.model.subject.Sujeto;

public class Medidor extends Sujeto {

    private String temperatura;
    private ClimaOnline clima;

    public Medidor(ClimaOnline clima) {
        this.clima = clima;
    }

    public String leerTemperatura() {
        // Leo la temperatura del servicio web
        this.temperatura = this.clima.temperatura();
        this.notificar(this.temperatura);
        return this.temperatura;

    }
}