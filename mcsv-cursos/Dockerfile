FROM eclipse-temurin:17-alpine AS builder

WORKDIR /app/mcsv-cursos

COPY ./pom.xml /app

COPY ./mcsv-cursos/.mvn ./.mvn

COPY ./mcsv-cursos/mvnw .

COPY ./mcsv-cursos/pom.xml .
# TODA LA COMPILACIÓN DE src/main y src/test SE SALTA, Y EMPAQUETA EL PROYECTO SIN EL CODIGO FUENTE, ADEMAS ELIMINA LA CARPETA TARGET
RUN ./mvnw clean package -Dmaven.test.skip -Dmaven.main.skip -Dspring-boot.repackage.skip && rm -r ./target/

# COPIA LA CARPETA SRC (ES DECIR TODDO EL CODIGO FUENTE)
COPY ./mcsv-cursos/src ./src

# OMITIR LOS TEST QUE SE HACEN AL CREAR EL .jar
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:17-alpine

WORKDIR /app

RUN mkdir ./logs

COPY --from=builder /app/mcsv-cursos/target/mcsv-cursos-0.0.1-SNAPSHOT.jar .

ENV PORT=8002

EXPOSE $PORT

#ENTRYPOINT ["java", "-jar", "mcsv-cursos-0.0.1-SNAPSHOT.jar"]
CMD ["java", "-jar", "mcsv-cursos-0.0.1-SNAPSHOT.jar"]

