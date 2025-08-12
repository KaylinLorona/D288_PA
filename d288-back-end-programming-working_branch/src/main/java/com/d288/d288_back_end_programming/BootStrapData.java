package com.d288.d288_back_end_programming;

import com.d288.d288_back_end_programming.dao.CustomerRepository;
import com.d288.d288_back_end_programming.dao.DivisionRepository;
import com.d288.d288_back_end_programming.entities.Customer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }


    @Override
    public void run(String... args) throws Exception {
        if(customerRepository.count() == 1) {
            Customer sam = new Customer();
            sam.setFirstName("Sam");
            sam.setLastName("John");
            sam.setAddress("123 Street Drive");
            sam.setPostal_code("12345");
            sam.setPhone("2222222222");
            sam.setDivision(divisionRepository.getReferenceById(2L));
            customerRepository.save(sam);

            Customer kaylin = new Customer();
            kaylin.setFirstName("Kaylin");
            kaylin.setLastName("Taylor");
            kaylin.setAddress("345 Street Drive");
            kaylin.setPostal_code("23456");
            kaylin.setPhone("3333333333");
            kaylin.setDivision(divisionRepository.getReferenceById(5L));
            customerRepository.save(kaylin);

            Customer arya = new Customer();
            arya.setFirstName("Arya");
            arya.setLastName("Jayne");
            arya.setAddress("456 Street Drive");
            arya.setPostal_code("34567");
            arya.setPhone("4444444444");
            arya.setDivision(divisionRepository.getReferenceById(29L));
            customerRepository.save(arya);

            Customer lincoln = new Customer();
            lincoln.setFirstName("Lincoln");
            lincoln.setLastName("James");
            lincoln.setAddress("567 Street Drive");
            lincoln.setPostal_code("45678");
            lincoln.setPhone("5555555555");
            lincoln.setDivision(divisionRepository.getReferenceById(102L));
            customerRepository.save(lincoln);

            Customer mesha = new Customer();
            mesha.setFirstName("Mesha");
            mesha.setLastName("Stinker");
            mesha.setAddress("678 Street Drive");
            mesha.setPostal_code("56789");
            mesha.setPhone("6666666666");
            mesha.setDivision(divisionRepository.getReferenceById(101L));
            customerRepository.save(mesha);
        }
    }
}
