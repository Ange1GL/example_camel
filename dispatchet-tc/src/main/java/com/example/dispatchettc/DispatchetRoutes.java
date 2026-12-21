package com.example.dispatchettc;

import org.apache.camel.Exchange;
import org.apache.camel.ExchangePattern;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class DispatchetRoutes extends RouteBuilder {
    @Override
    public void configure() {
        restConfiguration().component("platform-http");

        rest("/dispatchet").post("/transfer").consumes("application/json").produces("application/json")
            .to("direct:transfer");

        from("direct:transfer")
            .log("Dispatchet <- ${body}")
            .removeHeaders("CamelHttp*")
            .setHeader(Exchange.HTTP_METHOD, constant("POST"))
            .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
            .to("http://{{gateway.orquestation.host}}/orquestation/authorize?bridgeEndpoint=true")
            .convertBodyTo(String.class)
            .log("Dispatchet got response ${body}")
            // fire-and-forget to the Artemis queue
            .to(ExchangePattern.InOnly, "jms:queue:tc.responses");

        // consumidor de la cola embebida: deja evidencia en el log de que el mensaje llego
        from("jms:queue:tc.responses")
            .log("tc.responses -> ${body}");
    }
}
