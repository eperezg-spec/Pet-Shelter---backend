# Pet Shelter

Esto es un proyecto que cada vez que leo el nombre, automáticamente pienso es
en [esta cosa](https://youtu.be/vlIsU7ImU0w). Pero lo que es necesario son las
siguientes herramientas para montar el proyecto:
 * [maven](https://maven.apache.org/what-is-maven.html)
 * El archivo `pom.xml` para instalar `Spring-boot`

## Utilidades para el front-end

* [Flutter SDK](https://docs.flutter.dev/install/manual)

Y a continuación, varias sugeriencias dadas por IntelliJ:

* [Lab: Write your first Flutter app](https://docs.flutter.dev/get-started/codelab)
* [Cookbook: Useful Flutter samples](https://docs.flutter.dev/cookbook)

## Precauciones al correr back-end

Usar el commando `Expand-Archive -Path .\Downloads\flutter_windows_3.35.7-stable.zip -Destination .\develop\`
dentro de powershell para luego escribir en las variables de entorno la
variable `%USERPROFILE%\develop\flutter\bin`.

Para agregar las credenciales a las bases de datos, se tiene que crear un archivo llamado
`./src/main/resources/application.properties` el cual contendrá las siguientes líneas:

```
spring.application.name=<Nombre del proyecto>
server.port=<Número de puerto>
spring.datasource.url=jdbc:postgresql://localhost:5432/<base de datos>
spring.datasource.username=<Nombre de usuario>
spring.datasource.password=<Contraseña de usuario>
spring.jpa.database_platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```


Si se va a correr en manual, se tienen que ejecutar estos comandos para
hacer que el back-end funcione

```sh
mvn clean compile
mvn spring-boot:run
```