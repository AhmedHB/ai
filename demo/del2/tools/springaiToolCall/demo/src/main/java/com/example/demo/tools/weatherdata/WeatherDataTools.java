package com.example.demo.tools.weatherdata;

import com.example.demo.tools.superhero.model.SuperheroResponse;
import com.example.demo.tools.superhero.model.SuperheroSearchResponse;
import com.example.demo.tools.weatherdata.model.WeatherData;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class WeatherDataTools {
    @Value("${app.integration.super-hero.api-key}")
    private String apiKey;

    @Value("${app.integration.super-hero.base-url}")
    private String url;

    private final RestClient restClient;

    @Autowired
    public WeatherDataTools(@Qualifier( "WeatherDataToolsConfig") RestClient restClient) {
        this.restClient = restClient;
    }

    @Tool(description = "Get the current weather provided the latitude and longitude")
    public WeatherData getWeather(double latitude, double longitude) {
        System.out.println("Get the current weather provided the latitude and longitude");
        System.out.println("Latitude: " + latitude);
        System.out.println("Longitude: " + longitude);
        System.out.println("API Key: " + apiKey);

        WeatherData resp = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("?lat={latitude}&lon={longitude}&appid={apiKey}")
                        .build(latitude, longitude, apiKey))
                .retrieve()
                .onStatus(status -> status.isError(), (req, res) -> {
                    String body = new String(res.getBody().readAllBytes());
                    throw new IllegalStateException("Upstream status=" + res.getStatusCode()
                            + ", contentType=" + res.getHeaders().getContentType()
                            + ", body=" + body);
                })
                .body(WeatherData.class);

        return resp;
    }

    @Tool(description = "Get the current date and time in the user's timezone")
    String getCurrentDateTime() {
        return LocalDateTime.now().atZone(LocaleContextHolder.getTimeZone().toZoneId()).toString();
    }

    @Tool(description = "Set a user alarm for the given time, provided in ISO-8601 format")
    void setAlarm(String time) {
        LocalDateTime alarmTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        System.out.println("Alarm set for " + alarmTime);
    }
}
