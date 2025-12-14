package br.com.hazforge.mapper;

import br.com.hazforge.dto.CustomerDTO;
import br.com.hazforge.entity.Customer;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class CustomerMapper {

    public CustomerDTO  toCustomerDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();

        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setAddress(customer.getAddress());
        dto.setAge(customer.getAge());

        return dto;

    }

    public List<CustomerDTO>  toCustomerDTO(List<Customer> customers) {
        return customers.stream().map(this::toCustomerDTO).collect(Collectors.toList());
    }

    public Customer toEntity(CustomerDTO dto) {
        Customer entity = new Customer();

        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
        entity.setAddress(dto.getAddress());
        entity.setAge(dto.getAge());

        return entity;
    }
}
