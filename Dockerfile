# Build the image (Build jar with maven)

FROM maven:3.9-eclips-temurin-17 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn -q dependency:go-offline

COPY src ./src

RUN mvn -q package -DskipTest

# Run the image

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from = build /app/target/feedback-api.jar app.jar

EXPOSE 8080

ENTRYPOINT ["jave", "-jar", "app.jar"]

