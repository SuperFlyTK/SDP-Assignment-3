package main.java.com.example.adapter;

public class Client {
    private TemperatureProvider temperatureProvider;

    public Client(TemperatureProvider temperatureProvider) {
        this.temperatureProvider = temperatureProvider;
    }

    public void displayTemperature() {
        System.out.println("Current temperature: " +
                String.format("%.1f", temperatureProvider.getTemperatureInC()) + "°C");
    }

    public static void main(String[] args) {
        WeatherAPI weatherAPI = new WeatherAPI();
        TemperatureProvider adapter = new WeatherAPIAdapter(weatherAPI);
        Client client = new Client(adapter);

        client.displayTemperature();
    }
}