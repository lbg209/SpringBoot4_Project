package com.inspire7.myspringbootproject4.repository;

import com.inspire7.myspringbootproject4.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class CustomerRepositoryTest {

    @Autowired
    CustomerRepository customerRepository;

    @Test
    void testInsert() {
        Customer customer = new Customer();
        customer.setCustomerId("B001");
        customer.setCustomerName("스프링B");

        Customer addedCustomer = customerRepository.save(customer);

        assertThat(addedCustomer).isNotNull();
        assertThat(addedCustomer.getCustomerId()).isEqualTo("B001");
        assertThat(addedCustomer.getCustomerName()).isEqualTo("스프링B");
    }

    //Customer 수정
    @Test
    void testUpdate() {
        Customer customer = customerRepository.findByCustomerId("A001")
                .orElseGet(() -> new Customer());
        customer.setCustomerName("SpringA");
        Customer saveCustomer = customerRepository.save(customer);
        assertThat(saveCustomer.getCustomerName()).isEqualTo("SpringA");
    }

    @Test
    @Transactional(readOnly = true)
    void testRead() {
        Optional<Customer> optionalCustomer = customerRepository.findByCustomerId("B001");

        if (optionalCustomer.isPresent()) {
            Customer existCustomer = optionalCustomer.get();
            assertThat(existCustomer.getCustomerId()).isEqualTo("B001");
        }

        optionalCustomer.ifPresent(customer -> System.out.println("customer = " + customer.getCustomerName()));
    }

    //3.Customer 조회 ( 값이 일치하는 Customer 존재하지 않는 경우 )
    @Test
    void testReadNotFound() {
        //Optional orElseGet(Supplier supplier)
        //함수형인터페이스 Supplier 추상메서드 T get()

        Customer existCustomer = customerRepository.findByCustomerId("B001")  //Optional<Customer>
                .orElseGet(() -> new Customer());
        //Customer가 값이 있는 경우는 성공함
        assertThat(existCustomer.getCustomerId()).isNotNull();

        Customer notExistCustomer = customerRepository.findByCustomerId("F001")  //Optional<Customer>
                .orElseGet(() -> new Customer());
        //Customer가 값이 없는 경우는 성공함
        assertThat(notExistCustomer.getCustomerId()).isNull();
    }

    @Test
    void testReadNotFoundException() {
        //Optional orElseThrow(Supplier<? extends X> supplier)
        // <X extends Throwable>
        //함수형인터페이스 Supplier 추상메서드 X get()
        Customer existCustomer = customerRepository.findByCustomerId("B001")
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));
        assertThat(existCustomer.getCustomerId()).isNotNull();

        Customer notExistCustomer = customerRepository.findByCustomerId("F001")
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));
        assertThat(notExistCustomer.getCustomerId()).isNull();
    }
}