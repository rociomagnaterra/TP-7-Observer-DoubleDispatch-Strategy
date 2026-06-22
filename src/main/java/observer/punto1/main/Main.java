package observer.punto1.main;

import observer.punto1.model.concreteObserver.Archivo;
import observer.punto1.model.concreteObserver.Consola;
import observer.punto1.model.concreteSubject.Medidor;
import observer.punto1.model.observer.Observer;
import observer.punto1.service.ClimaOnline;
import observer.punto1.service.WeatherChannelService;

public class Main {
    public static void main(String[] args) {

        ClimaOnline clima = new WeatherChannelService();
        Medidor medidor = new Medidor(clima);

        //se instancia el archivo de tipo observer
        Observer archivo = new Archivo("C:/Users/mariR/OneDrive/Escritorio/ArchivoTemperatura.txt");
        //se agrega el observador archivo al sujeto.
        medidor.agregarObservadores(archivo);
        //lee la temperatura.
        medidor.leerTemperatura();

        Observer consola = new Consola();
        medidor.agregarObservadores(consola);
        medidor.leerTemperatura();

    }
}
