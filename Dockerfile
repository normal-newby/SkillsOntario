FROM eclipse-temurin:8-jre-alpine

WORKDIR /app

COPY target/SkillsOntario-1.0-SNAPSHOT.jar app.jar

CMD ["java", "-jar", "app.jar"]