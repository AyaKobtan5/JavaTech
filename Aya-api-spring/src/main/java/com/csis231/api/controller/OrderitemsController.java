package com.csis231.api.controller;

import com.csis231.api.model.Orderitems;
import com.csis231.api.service.OrderitemsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/orderitemss")
public class OrderitemsController {

    private final OrderitemsService orderitemsService;

    public OrderitemsController(OrderitemsService orderitemsService) {
        this.orderitemsService = orderitemsService;
    }

    @GetMapping
    public List<Orderitems> getAllOrderitemss() {
        return orderitemsService.getAllOrderitemss();
    }

    @PostMapping
    public ResponseEntity<Orderitems> createOrderitems(@Valid @RequestBody Orderitems orderitems) {
        Orderitems savedOrderitems = orderitemsService.createOrderitems(orderitems);
        return new ResponseEntity<Orderitems>(savedOrderitems, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Orderitems> getOrderitemsById(@PathVariable Long id) {
        return ResponseEntity.ok(orderitemsService.getOrderitemsById(id));
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Object> updateOrderitems(@PathVariable Long id, @Valid @RequestBody Orderitems orderitemsDetails, BindingResult result) {
//        if (result.hasErrors()) {
//            return ResponseEntity.badRequest().body("Invalid orderitems data");
//        }
//        Orderitems updatedOrderitems = orderitemsService.updateOrderitems(id, orderitemsDetails);
//        return ResponseEntity.ok(updatedOrderitems);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteOrderitems(@PathVariable Long id) {
//        orderitemsService.deleteOrderitems(id);
//        return ResponseEntity.noContent().build();
//    }
}