FROM amazoncorretto:24 AS builder

WORKDIR /app

RUN dnf install -y tar gzip && dnf clean all

COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

RUN chmod +x mvnw

RUN ./mvnw dependency:go-offline

COPY src src

RUN ./mvnw -Dmaven.test.skip=true clean package


FROM amazoncorretto:24

WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]
