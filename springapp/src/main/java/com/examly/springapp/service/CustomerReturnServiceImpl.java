package com.examly.springapp.service;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    @Autowired
    private CustomerReturnRepository customerReturnRepository;

    @Override
    public CustomerReturn addCustomerReturn(CustomerReturn customerReturn) {
        return customerReturnRepository.save(customerReturn);
    }

    @Override
    public List<CustomerReturn> findAllCustomerReturns() {
        return customerReturnRepository.findAll();
    }

    @Override
    public Optional<CustomerReturn> findCustomerReturnById(Long id) {
        return customerReturnRepository.findById(id);
    }
}
