ARG SERVICE
FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY common ./common
COPY config-server ./config-server
COPY discovery-service ./discovery-service
COPY api-gateway ./api-gateway
COPY identity-service ./identity-service
COPY user-service ./user-service
COPY product-service ./product-service
COPY search-service ./search-service
COPY cart-service ./cart-service
COPY wishlist-service ./wishlist-service
COPY order-service ./order-service
COPY payment-service ./payment-service
COPY coupon-service ./coupon-service
COPY review-service ./review-service
COPY notification-service ./notification-service
COPY seller-service ./seller-service
COPY admin-service ./admin-service
COPY analytics-service ./analytics-service
RUN mvn -B -Dmaven.test.skip=true -pl ${SERVICE} -am package

FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
ARG SERVICE
COPY --from=build /workspace/${SERVICE}/target/${SERVICE}-0.0.1-SNAPSHOT.jar ./app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
