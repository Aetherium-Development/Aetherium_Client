package club.aetherium.api.util.impl.general;

import com.google.gson.Gson;
import lombok.SneakyThrows;
import org.apache.commons.io.IOUtils;

import java.net.URI;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
public class WeatherUtil {
    private static final String URL = "https://api.open-meteo.com/v1/forecast";
    private static WeatherData weatherData;

    private static String getParameters(String latitude, String longitude) {
        return "?latitude=" + latitude + "&longitude=" + longitude + "&current=temperature_2m,wind_speed_10m&hourly=temperature_2m,relative_humidity_2m,wind_speed_10m";
    }

    public static String getWeatherURI(String latitude, String longitude) {
        return URL + getParameters(latitude, longitude);
    }

    // Define a class to represent the structure of your JSON response
    private static class WeatherData {
        private CurrentData current;

        // Add other fields as needed

        private static class CurrentData {
            private String temperature_2m;
            private String wind_speed_10m;

            // Add other fields as needed
        }
    }

    @SneakyThrows
    public static String getTemperature() {
        String latitude = IPUtil.getLatitude();
        String longitude = IPUtil.getLongitude();

        String str;

        if (weatherData != null) {
            return weatherData.current.temperature_2m + "°C";
        } else {
            String response = IOUtils.toString(new URI(getWeatherURI(latitude, longitude)));
            WeatherData weatherData = new Gson().fromJson(response, WeatherData.class);
            WeatherUtil.weatherData = weatherData;
            str = weatherData.current.temperature_2m + "°C";
        }

        System.out.println(str);

        return str;
    }

    public static String getWindSpeed() {
        try {
            String latitude = IPUtil.getLatitude();
            String longitude = IPUtil.getLongitude();

            if (weatherData != null) {
                System.out.println(weatherData.current.wind_speed_10m + "km/h");
                return weatherData.current.wind_speed_10m + "km/h";
            } else {
                String response = IOUtils.toString(new URI(getWeatherURI(latitude, longitude)));
                WeatherData weatherData = new Gson().fromJson(response, WeatherData.class);
                WeatherUtil.weatherData = weatherData;
                System.out.println(weatherData.current.wind_speed_10m + "km/h");
                return weatherData.current.wind_speed_10m + "km/h";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "0km/h";
        }
    }
}
