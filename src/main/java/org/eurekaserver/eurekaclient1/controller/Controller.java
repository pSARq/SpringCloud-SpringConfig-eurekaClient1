package org.eurekaserver.eurekaclient1.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(
        path = "/api",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class Controller {
    @GetMapping("/test")
    public Mono<String> test() {
        return Mono.just("Hello from Eureka Client 1!");
    }
}
