package com.example.orquestation;

import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrquestationRoutes extends RouteBuilder {
    @Override
    public void configure() {
        restConfiguration().component("platform-http");

        rest("/orquestation").post("/authorize").consumes("application/json").produces("application/json")
            .to("direct:orchestrate");

        from("direct:orchestrate")
            .log("Orquestation <- ${body}")
            .removeHeaders("CamelHttp*")
            .setHeader(Exchange.HTTP_METHOD, constant("POST"))
            .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
            .to("http://{{gateway.ecs.host}}/ecs/authorize?bridgeEndpoint=true")
            .convertBodyTo(String.class)
            .log("Orquestation -> ${body}");
    }
}
