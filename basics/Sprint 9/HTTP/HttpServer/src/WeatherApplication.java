public class WeatherApplication {
    private final WeatherClient weatherClient;

    public WeatherApplication() {
        this.weatherClient = new WeatherClient();
    }

    // метод для отображения погоды
    public void displayWeather(String city) {
        // замените данные на динамические, полученные через weatherClient

        String weatherInfo = weatherClient.getWeatherData(city);
        System.out.println(weatherInfo);
    }
}