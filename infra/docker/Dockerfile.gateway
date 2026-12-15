FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /workspace
COPY pom.xml .
COPY platform platform
COPY apps apps
RUN mvn -B -ntp clean package -pl apps/gateway -am -DskipTests -Dmaven.javadoc.skip=true

FROM eclipse-temurin:17-jre
WORKDIR /app
RUN adduser --disabled-password --gecos "" appuser && chown -R appuser /app
USER appuser
COPY --from=builder /workspace/apps/gateway/target/*.jar /app/gateway.jar
# Gateway JVM: Netty pooled allocator is MANDATORY for reactive apps
ENV JAVA_OPTS="-Xms256m -Xmx768m -XX:+UseG1GC -Dio.netty.allocator.type=pooled"
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/gateway.jar"]