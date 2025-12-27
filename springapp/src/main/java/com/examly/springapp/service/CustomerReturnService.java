package com.examly.springapp.service;

import com.examly.springapp.model.CustomerReturn;
import java.util.List;
import java.util.Optional;

public interface CustomerReturnService {
    CustomerReturn addCustomerReturn(CustomerReturn customerReturn);

    List<CustomerReturn> findAllCustomerReturns();

    Optional<CustomerReturn> findCustomerReturnById(Long id);
}
