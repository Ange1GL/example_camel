# Camel + Spring Boot demo (3 microservices)

dispatchet-tc (8081) -> orquestation (8082) -> ecs-service (8083), response back, then dispatchet-tc publishes it to the queue `tc.responses`.

La cola es un broker **Artemis embebido** dentro de `dispatchet-tc`: no se necesita Docker ni instalar nada.
Los microservicios se llaman entre sí por `localhost` (hosts en cada `application.properties`: `gateway.*.host`).

1. En 3 terminales: `mvn spring-boot:run` dentro de ecs-service, orquestation y dispatchet-tc (en ese orden)
2. Test:
   curl -X POST localhost:8081/dispatchet/transfer -H "Content-Type: application/json" -d '{"amount":100.5,"cardNumber":"4111111111111111","cardNumberDestination":"5500000000000004"}'
   -> {"authCode":"2004"}
   En el log de dispatchet-tc aparece `tc.responses -> {"authCode":"2004"}` (mensaje consumido de la cola).

## IntelliJ IDEA
- Abrir la carpeta raíz (`example_camel`) o su `pom.xml` → *Open as Project*. Requiere JDK 21.
- Si no aparecen los módulos: clic derecho en `pom.xml` raíz → *Add as Maven Project* (o pestaña Maven → *Reload All Maven Projects*).
- Build por consola sin Maven instalado: `./mvnw verify` (Windows: `mvnw.cmd verify`).
