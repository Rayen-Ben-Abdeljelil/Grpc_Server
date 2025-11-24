FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY target/grpc-java-lab-1.0-SNAPSHOT.jar app.jar

EXPOSE 50051
EXPOSE 50052

CMD ["java", "-jar", "app.jar"]
