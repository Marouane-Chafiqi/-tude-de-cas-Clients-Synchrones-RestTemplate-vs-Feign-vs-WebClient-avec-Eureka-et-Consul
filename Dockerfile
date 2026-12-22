FROM maven:3.9-eclipse-temurin-17 AS build
ARG MODULE
ARG DISCOVERY=eureka
WORKDIR /src
COPY . .
RUN mvn -q -DskipTests package -P$DISCOVERY -pl $MODULE -am && cp $MODULE/target/app.jar /app.jar
FROM eclipse-temurin:17-jre
COPY --from=build /app.jar /app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
