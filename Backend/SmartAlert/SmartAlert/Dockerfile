FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src src
RUN mvn -B -ntp package -DskipTests

FROM eclipse-temurin:25-jre
COPY --from=build /app/target/*.jar /app.jar
USER 10001
ENTRYPOINT ["java","-jar","/app.jar"]
