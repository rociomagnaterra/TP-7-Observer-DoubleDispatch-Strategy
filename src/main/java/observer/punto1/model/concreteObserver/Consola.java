package observer.punto1.model.concreteObserver;

import observer.punto1.model.observer.Observer;

public class Consola implements Observer {

    @Override
    public void update(String data) {
        String linea = data.replace("°C", "").replace(",", ".").trim();

        try {
            double temperatura = Double.parseDouble(linea);

            System.out.println("[CONSOLA] Temperatura leída: " + data);
            if (temperatura < 12) {
                System.out.println("¡Hace frío, se encenderá la caldera! ❄️🔥");
            } else if (temperatura > 17) {
                System.out.println("¡Hace calor, se encenderá el aire acondicionado! ☀️❄️");
            } else {
                System.out.println("Temperatura agradable. No se requiere acción. 🌤️");
            }
        } catch (NumberFormatException e) {
            System.err.println("[CONSOLA] Error: La temperatura '" + data + "' no es válida.");
        }
    }
}

