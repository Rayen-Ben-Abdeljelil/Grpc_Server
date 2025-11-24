package com.example.weather;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;
import com.example.weather.CityRequest;
import com.example.weather.TemperatureResponse;
import com.example.weather.WeatherServiceGrpc;

import java.io.IOException;
import java.util.logging.Logger;

public class WeatherServer2 {

    private static final Logger logger = Logger.getLogger(WeatherServer2.class.getName());
    private final Server server;

    public WeatherServer2(int port, double temperature) throws IOException {
        server = ServerBuilder.forPort(port)
                .addService(new WeatherServiceImpl(temperature))
                .build();
    }

    public void start() throws IOException {
        server.start();
        logger.info("Server started, listening on " + server.getPort());
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.err.println("*** shutting down gRPC server since JVM is shutting down");
            WeatherServer2.this.stop();
            System.err.println("*** server shut down");
        }));
    }

    public void stop() {
        if (server != null) {
            server.shutdown();
        }
    }

    public void blockUntilShutdown() throws InterruptedException {
        if (server != null) {
            server.awaitTermination();
        }
    }

    static class WeatherServiceImpl extends WeatherServiceGrpc.WeatherServiceImplBase {
        private final double temperature;

        WeatherServiceImpl(double temperature) {
            this.temperature = temperature;
        }

        @Override
        public void getTemperature(CityRequest request, StreamObserver<TemperatureResponse> responseObserver) {
            String city = request.getCity();
            TemperatureResponse response = TemperatureResponse.newBuilder()
                    .setCity(city)
                    .setTemperature(temperature)
                    .build();
            System.out.println("Received request for city: " + city + " -> returning " + temperature + "°C");
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        int port = 50052;
        double temp = 26.0;
        WeatherServer2 server = new WeatherServer2(port, temp);
        server.start();
        server.blockUntilShutdown();
    }
}
