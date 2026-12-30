FROM eclipse-temurin:21-jre-alpine
COPY target/orders.jar /orders.jar
ENTRYPOINT ["java","-jar","/orders.jar"]
