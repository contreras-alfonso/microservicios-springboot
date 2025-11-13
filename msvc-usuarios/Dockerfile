ARG MSVC_NAME=msvc-usuarios

FROM eclipse-temurin:17-alpine AS builder

ARG MSVC_NAME

WORKDIR /app/$MSVC_NAME

COPY ./pom.xml /app

COPY ./$MSVC_NAME/.mvn ./.mvn

COPY ./$MSVC_NAME/mvnw .

COPY ./$MSVC_NAME/pom.xml .
# TODA LA COMPILACIÓN DE src/main y src/test SE SALTA, Y EMPAQUETA EL PROYECTO SIN EL CODIGO FUENTE, ADEMAS ELIMINA LA CARPETA TARGET
RUN ./mvnw clean package -Dmaven.test.skip -Dmaven.main.skip -Dspring-boot.repackage.skip && rm -r ./target/

# COPIA LA CARPETA SRC (ES DECIR TODDO EL CODIGO FUENTE)
COPY ./$MSVC_NAME/src ./src

# OMITIR LOS TEST QUE SE HACEN AL CREAR EL .jar
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:17-alpine

ARG MSVC_NAME

WORKDIR /app

RUN mkdir ./logs

# Se crea de nuevo el argumento, por que es otra imagen, una nueva
#ARG MSVC_NAME=msvc-usuarios

ARG TARGET_FOLDER=/app/$MSVC_NAME/target

COPY --from=builder $TARGET_FOLDER/msvc-usuarios-0.0.1-SNAPSHOT.jar .

#COPY --from=builder /app/msvc-usuarios/target/msvc-usuarios-0.0.1-SNAPSHOT.jar .

ARG PORT_APP=8001

ENV PORT=$PORT_APP

EXPOSE $PORT

#CMD sleep 20 && java -jar msvc-usuarios-0.0.1-SNAPSHOT.jar
#ENTRYPOINT ["java", "-jar", "msvc-usuarios-0.0.1-SNAPSHOT.jar"]
CMD ["java", "-jar", "msvc-usuarios-0.0.1-SNAPSHOT.jar"]
