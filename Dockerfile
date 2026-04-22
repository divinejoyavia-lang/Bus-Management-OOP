FROM eclipse-temurin:17-jdk
COPY busmanagement.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]