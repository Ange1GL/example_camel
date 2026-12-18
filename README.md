# Camel + Spring Boot demo (3 microservices)

dispatchet-tc (8081) -> orquestation (8082) -> ecs-service (8083), response back, then dispatchet-tc publishes it to Artemis queue `tc.responses`.

1. `docker compose up -d`  (Artemis: 61616, console http://localhost:8161, artemis/artemis)
2. In 3 terminals: `mvn spring-boot:run` inside ecs-service, orquestation, dispatchet-tc
3. Test:
   curl -X POST localhost:8081/dispatchet/transfer -H "Content-Type: application/json" -d '{"amount":100.5,"cardNumber":"4111111111111111","cardNumberDestination":"5500000000000004"}'
   -> {"authCode":"2004"}

## IntelliJ IDEA
- Abrir la carpeta raíz (`example_camel`) o su `pom.xml` → *Open as Project*. Requiere JDK 17.
- Si no aparecen los módulos: clic derecho en `pom.xml` raíz → *Add as Maven Project* (o pestaña Maven → *Reload All Maven Projects*).
- Build por consola sin Maven instalado: `./mvnw verify` (Windows: `mvnw.cmd verify`).
