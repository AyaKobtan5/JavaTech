package com.csis231.api.model;

import jakarta.persistence.*;

@Entity
public class Orderitems {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "order_items_id", nullable = false)
    private Integer orderItemsId;
    @Basic
    @Column(name = "unit_price", nullable = true, precision = 0)
    private Double unitPrice;

    public Integer getOrderItemsId() {
        return orderItemsId;
    }

    public void setOrderItemsId(Integer orderItemsId) {
        this.orderItemsId = orderItemsId;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Orderitems that = (Orderitems) o;

        if (orderItemsId != null ? !orderItemsId.equals(that.orderItemsId) : that.orderItemsId != null) return false;
        if (unitPrice != null ? !unitPrice.equals(that.unitPrice) : that.unitPrice != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = orderItemsId != null ? orderItemsId.hashCode() : 0;
        result = 31 * result + (unitPrice != null ? unitPrice.hashCode() : 0);
        return result;
    }
}
