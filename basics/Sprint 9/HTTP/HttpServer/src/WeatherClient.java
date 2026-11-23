import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherClient {
    private final HttpClient client;

    public WeatherClient() {
        this.client = HttpClient.newHttpClient();
    }

    public String getWeatherData(String code) {
        URI url = URI.create("https://d5dgtdakjvllniurrujf.apigw.yandexcloud.net/weather-api?scale=C&city=" + code);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(url)
                .GET()
                .build();

        try {
            HttpResponse<String> response = this.client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                return "Что-то пошло не так. Сервер вернул код состояния: " + response.statusCode();
            }

            JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonObject citiesObject = jsonObject.getAsJsonObject("cities");
            JsonObject cityObject = citiesObject.getAsJsonObject(code);

            String cityName = cityObject.get("city").getAsString();
            String conditions = cityObject.get("conditions").getAsString();
            String temperature = cityObject.get("temperature").getAsString();

            return "Город: " + cityName + ". " + conditions + ", " + temperature;


        } catch (IOException | InterruptedException e) {
            return "\"Во время выполнения запроса возникла ошибка.\n" +
                    "  Проверьте, пожалуйста, параметры запроса и повторите попытку.\"";
        }
    }
}
