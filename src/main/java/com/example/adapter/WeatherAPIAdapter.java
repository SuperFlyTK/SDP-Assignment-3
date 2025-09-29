package main.java.com.example.adapter;

public class WeatherAPIAdapter implements TemperatureProvider {
    private WeatherAPI weatherAPI;

    public WeatherAPIAdapter(WeatherAPI weatherAPI) {
        this.weatherAPI = weatherAPI;
    }

    @Override
    public double getTemperatureInC() {
        double tempInF = weatherAPI.getTemperatureInF();
        return (tempInF - 32) * 5 / 9;
    }
}