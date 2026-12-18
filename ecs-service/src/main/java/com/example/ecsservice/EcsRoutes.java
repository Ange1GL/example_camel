package com.example.ecsservice;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

/** Emulates a legacy backend (Mainframe/COBOL): always answers authCode 2004. */
@Component
public class EcsRoutes extends RouteBuilder {
    @Override
    public void configure() {
        restConfiguration().component("platform-http");

        rest("/ecs").post("/authorize").consumes("application/json").produces("application/json")
            .to("direct:legacy");

        from("direct:legacy")
            .log("ECS <- ${body}")
            .setBody(constant("{\"authCode\":\"2004\"}"))
            .log("ECS -> ${body}");
    }
}
