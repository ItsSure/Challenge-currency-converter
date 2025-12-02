package main.java.conversor;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;

public class ConvertirDivisas {
    public ExchangeRateResponse convert(String apikey, String from, String to, int amount) {
        String url = """
                https://v6.exchangerate-api.com/v6/%s/pair/%s/%s/%d
                """.formatted(apikey, from, to, amount).strip();
        URI direccion = URI.create(url);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(direccion).build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), ExchangeRateResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener la respuesta de la API.");
        }
    }
}
