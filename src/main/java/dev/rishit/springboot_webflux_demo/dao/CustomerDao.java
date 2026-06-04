package dev.rishit.springboot_webflux_demo.dao;

import dev.rishit.springboot_webflux_demo.dto.Customer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;
import java.util.stream.IntStream;

@Component
@Slf4j
public class CustomerDao {

    public List<Customer> getCustomers(){
        return IntStream.range(1, 10)
                .peek(i -> {
                        try {
                            Thread.sleep(1000);
                        }catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                )
                .peek(i -> log.info("processing count: {}", i))
                .mapToObj(obj -> new Customer(obj, "Customer" + obj))
                .toList();
    }

    public Flux<Customer> getCustomersReactive(){
        return Flux.range(1,10)
                .delayElements(Duration.ofSeconds(1))
                .doOnNext(i -> log.info("Reactive Processing count: {}", i))
                .map(obj -> new Customer(obj, "Customer" + obj));
    }

}
