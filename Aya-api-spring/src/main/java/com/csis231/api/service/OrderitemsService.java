package com.csis231.api.service;

import com.csis231.api.exception.ResourceNotFoundException;
import com.csis231.api.model.Orderitems;
import com.csis231.api.repository.OrderitemsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderitemsService {

    private final OrderitemsRepository orderitemsRepository;

    @Autowired
    public OrderitemsService(OrderitemsRepository orderitemsRepository) {
        this.orderitemsRepository = orderitemsRepository;
    }

    public List<Orderitems> getAllOrderitemss() {
        return orderitemsRepository.findAll();
    }

    public Orderitems getOrderitemsById(Long id) {
        return orderitemsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Orderitems not found"));
    }

    public Orderitems createOrderitems(Orderitems orderitems) {
        return orderitemsRepository.save(orderitems);
    }

    // Update and delete methods would need to be customized based on the fields of the Orderitems class
}