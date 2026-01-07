import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Consulta {
    String apiKey = "8ec50f6adbfa613f6f9c6e3a";

    public MonedaDto consultaMoneda(String tipoMoneda) throws IOException, InterruptedException {
        String direccion = "https://v6.exchangerate-api.com/v6/"+apiKey+"/latest/" + tipoMoneda;
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(direccion))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        //MonedaDto json = response.body();
        //System.out.println(json);

        Gson gson = new Gson();
        MonedaDto miRespuesta = gson.fromJson(response.body(), MonedaDto.class);
        //System.out.println(miRespuesta);

        return miRespuesta;
    }
}
