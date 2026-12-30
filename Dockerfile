# Only the jar that the job "verify" tested goes in. No Maven here: we build once.
FROM eclipse-temurin:21-jre-alpine
# A user without rights: the shop never runs as root.
RUN adduser -D -u 10001 shop
USER shop
COPY target/orders.jar /app/orders.jar
# The commit of this image. The page /version gives it back.
ARG APP_COMMIT=unknown
ENV APP_COMMIT=$APP_COMMIT
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/orders.jar"]
