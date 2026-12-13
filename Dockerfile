# ===== Build stage =====
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B package -DskipTests

# ===== Runtime stage =====
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN addgroup -S wanderly && adduser -S wanderly -G wanderly
COPY --from=build /app/target/*.jar app.jar
USER wanderly
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=5s --start-period=40s --retries=3 \
  CMD wget -qO- http://localhost:8080/api/v1/productos >/dev/null 2>&1 || exit 1
ENTRYPOINT ["java", "-jar", "app.jar"]
