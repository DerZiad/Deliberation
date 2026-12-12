# syntax=docker/dockerfile:1

# ---- Build stage ---------------------------------------------------------
FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /app

# Resolve dependencies first so they are cached between builds
COPY pom.xml .
RUN --mount=type=cache,target=/root/.m2 mvn -B -q dependency:go-offline || true

COPY src ./src
RUN --mount=type=cache,target=/root/.m2 mvn -B -q -DskipTests package \
    && cp target/*.war /app/app.war

# ---- Runtime stage -------------------------------------------------------
FROM eclipse-temurin:11-jre
WORKDIR /app

RUN useradd --system --create-home --uid 1001 deliberation
COPY --from=build /app/app.war /app/app.war
USER deliberation

EXPOSE 8080
ENV JAVA_OPTS="-Xms256m -Xmx768m"
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/app.war"]
