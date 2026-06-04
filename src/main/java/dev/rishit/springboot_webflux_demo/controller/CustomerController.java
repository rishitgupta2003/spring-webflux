package dev.rishit.springboot_webflux_demo.controller;

import dev.rishit.springboot_webflux_demo.dto.Customer;
import dev.rishit.springboot_webflux_demo.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/")
    public List<Customer> getAllCustomer(){
        return customerService.loadAllCustomer();
    }

    @GetMapping(value = "/reactive", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Customer> getAllCustomerStream(){
        return customerService.loadAllCustomerReactive();
    }

}