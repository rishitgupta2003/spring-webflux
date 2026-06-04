package dev.rishit.springboot_webflux_demo.service;

import dev.rishit.springboot_webflux_demo.dao.CustomerDao;
import dev.rishit.springboot_webflux_demo.dto.Customer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerDao customerDao;

    public List<Customer> loadAllCustomer(){
        long start = System.currentTimeMillis();
        List<Customer> customers = customerDao.getCustomers();
        long end = System.currentTimeMillis();

        log.info("Total Execution Time: {}",(end - start));

        return customers;
    }

    public Flux<Customer> loadAllCustomerReactive(){
        long start = System.currentTimeMillis();
        Flux<Customer> customers = customerDao.getCustomersReactive();
        long end = System.currentTimeMillis();

        log.info("Total Execution Time: {}",(end - start));

        return customers;
    }
}
