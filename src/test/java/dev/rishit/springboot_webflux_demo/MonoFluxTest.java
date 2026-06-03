package dev.rishit.springboot_webflux_demo;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MonoFluxTest {

    @Test
    void testMono(){
        Mono<String> monoString = Mono.just("Rishit")
                .then(Mono.<String>error(new RuntimeException("Exception Occurred")))
                .log();

        monoString.subscribe(System.out::println, (e) -> System.out.println(e.getMessage()));
    }

    @Test
    void testFlux(){
        Flux<String> fluxString = Flux.just("Rishit", "John", "Bob", "Alice")
                .concatWithValues("Gupta", "Doe", "Kane", "Whitman").concatWith(Flux.<String>error(new RuntimeException("Exception Occurred")))
                .concatWithValues("Rakesh")
                .log();

        fluxString.subscribe(System.out::println, (e) -> System.out.println(e.getMessage()));
    }
}
