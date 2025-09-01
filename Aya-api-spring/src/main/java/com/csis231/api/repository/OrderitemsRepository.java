package com.csis231.api.repository;

import com.csis231.api.model.Orderitems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderitemsRepository extends JpaRepository<Orderitems, Long> {
}