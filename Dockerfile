FROM gradle:8.4-jdk21 AS builder
WORKDIR /home/app
COPY --chown=gradle:gradle . .
RUN gradle clean bootJar --no-daemon

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
# Copia qualquer arquivo .jar gerado (deve haver apenas um)
COPY --from=builder /home/app/build/libs/*.jar /app/original.jar
# Renomeia para app.jar
RUN mv /app/original.jar /app/app.jar
EXPOSE 8082
ENV JAVA_OPTS="-Xms256m -Xmx512m"
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]