# gRPC Java Lab - Skeleton

Files:
- src/main/proto/weather.proto : the protobuf contract
- src/main/java/com/example/weather/WeatherServer1.java
- src/main/java/com/example/weather/WeatherServer2.java
- src/main/java/com/example/weather/WeatherClient.java
- pom.xml

How to generate stubs and run:
1. Install protoc and ensure it's in PATH.
2. Build with Maven (which will generate the Java stubs via the protobuf-maven-plugin):
   mvn clean package
3. Run server1:
   java -cp target/grpc-java-lab-1.0-SNAPSHOT.jar com.example.weather.WeatherServer1
   (or run from your IDE)
4. Run server2:
   java -cp target/grpc-java-lab-1.0-SNAPSHOT.jar com.example.weather.WeatherServer2
5. Run client:
   java -cp target/grpc-java-lab-1.0-SNAPSHOT.jar com.example.weather.WeatherClient

Notes:
- The generated Java classes will be in package com.example.weather (WeatherProto, WeatherServiceGrpc, ...)
- The servers return fixed temperatures (25.0 and 26.0) and print a log upon receiving requests.
