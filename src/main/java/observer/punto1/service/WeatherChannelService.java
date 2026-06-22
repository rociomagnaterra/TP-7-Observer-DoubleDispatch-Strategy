package observer.punto1.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherChannelService implements ClimaOnline {
    private final String API_KEY = "8bdb66db3ee68d980523bc288b35d75a";

    @Override
    public String temperatura() {
        try {
            String ciudad = "Viedma,Argentina";
            String urlStr = "https://api.openweathermap.org/data/2.5/weather?q=" + ciudad +
                    "&units=metric&APPID=" + API_KEY;

            URL url = new URL(urlStr);
            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;
            while ((linea = reader.readLine()) != null) {
                respuesta.append(linea);
            }

            JSONObject json = new JSONObject(respuesta.toString());
            double temp = json.getJSONObject("punto4/main").getDouble("temp");

            return String.format("%.1f °C", temp);

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
