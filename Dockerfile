# syntax=docker/dockerfile:1.7

############################
# Stage 1 — Build
############################
FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace

# Copia file necessari alla cache delle dipendenze
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw -B -ntp dependency:go-offline

# Copia sorgenti e compila
COPY src src
RUN ./mvnw -B -ntp -DskipTests package && \
    cp target/*.jar app.jar && \
    java -Djarmode=tools -jar app.jar extract --layers --destination extracted

############################
# Stage 2 — Runtime
############################
FROM eclipse-temurin:21-jre AS runtime

# Utente non-root
RUN groupadd --system --gid 1001 spring && \
    useradd --system --uid 1001 --gid spring spring

WORKDIR /app

# Copia layer Spring Boot in ordine di "cambiabilità" (per max cache)
COPY --from=build /workspace/extracted/dependencies/ ./
COPY --from=build /workspace/extracted/spring-boot-loader/ ./
COPY --from=build /workspace/extracted/snapshot-dependencies/ ./
COPY --from=build /workspace/extracted/application/ ./

USER spring:spring

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=5s --start-period=30s --retries=3 \
  CMD wget -qO- http://localhost:8080/actuator/health/liveness || exit 1

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "org.springframework.boot.loader.launch.JarLauncher"]
