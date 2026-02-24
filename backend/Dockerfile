# Étape 1 : Construction (Build)
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# On copie le pom.xml qui se trouve dans le dossier devosp
COPY devosp/pom.xml .
# On télécharge les dépendances
RUN mvn dependency:go-offline

# On copie le dossier src qui se trouve dans devosp
COPY devosp/src ./src
# On compile
RUN mvn clean package -DskipTests

# Étape 2 : Exécution (Run)
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# On récupère le JAR généré
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]