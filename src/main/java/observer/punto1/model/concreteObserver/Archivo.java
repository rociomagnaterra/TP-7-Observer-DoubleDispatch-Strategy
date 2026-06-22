package observer.punto1.model.concreteObserver;

import observer.punto1.model.observer.Observer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Archivo implements Observer {
    private String path;

    public Archivo(String filePath){
        this.path = filePath;
    }

    @Override
    public void update(String data) {
        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String linea = String.format("[%s] Temperatura: %s%n", fechaHora, data);

        try {
            Files.write(
                    Paths.get(this.path),
                    linea.getBytes(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
            throw new RuntimeException("Error en Archivo.update()", e);
        }
    }
}

