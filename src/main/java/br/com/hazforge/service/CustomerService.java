package br.com.hazforge.service;

import br.com.hazforge.dto.CustomerDTO;
import br.com.hazforge.entity.Customer;
import br.com.hazforge.mapper.CustomerMapper;
import br.com.hazforge.repository.CustomerRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class CustomerService {

    @Inject
    CustomerRepository repository;

    @Inject
    CustomerMapper mapper;

    public List<CustomerDTO> findAll() {
        List<CustomerDTO> customers = mapper.toCustomerDTO(repository.findAll().list());
        return customers;
    }

    public void create(CustomerDTO dto) {
        Customer entity = mapper.toEntity(dto);
        repository.persist(entity);
    }

    public void update(Long id,CustomerDTO dto) {
        Customer customer = repository.findById(id);

        customer.setName(dto.getName());
        customer.setAge(dto.getAge());
        customer.setAddress(dto.getAddress());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customer.setAge(dto.getAge());

        repository.persist(customer);

    }

    public void delete(Long id) {
        repository.deleteById(id);
    }





}
