# Etapa 1: Compilación con Maven
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B clean package -DskipTests

# Etapa 2: Ejecución ligera en JRE/JDK 25
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app

# Render inyecta la variable PORT dinámicamente
ENV PORT=8080
EXPOSE 8080

COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -XX:+UseContainerSupport -jar app.jar"]
