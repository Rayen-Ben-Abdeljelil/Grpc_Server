package com.example.weather;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import com.example.weather.CityRequest;
import com.example.weather.TemperatureResponse;
import com.example.weather.WeatherServiceGrpc;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class WeatherClient {

    public static void main(String[] args) throws InterruptedException {
        List<String> hosts = Arrays.asList("localhost:50051", "localhost:50052");
        int requests = 8;
        for (int i = 0; i < requests; i++) {
            String target = hosts.get(i % hosts.size());
            String[] parts = target.split(":");
            String host = parts[0];
            int port = Integer.parseInt(parts[1]);

            ManagedChannel channel = ManagedChannelBuilder.forAddress(host, port)
                    .usePlaintext()
                    .build();

            WeatherServiceGrpc.WeatherServiceBlockingStub stub = WeatherServiceGrpc.newBlockingStub(channel);

            CityRequest req = CityRequest.newBuilder().setCity("Tunis").build();
            TemperatureResponse resp = stub.getTemperature(req);
            System.out.printf("Request %d → %s → %s %.1f°C%n", i+1, target, resp.getCity(), resp.getTemperature());

            channel.shutdownNow().awaitTermination(1, TimeUnit.SECONDS);
        }
    }
}
