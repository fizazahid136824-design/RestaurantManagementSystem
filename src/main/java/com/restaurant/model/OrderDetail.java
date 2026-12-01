
package com.restaurant.model;

public class OrderDetail {

    private int detailId;
    private int orderId;
    private int foodId;
    private int quantity;

    public OrderDetail() {
    }

    public OrderDetail(int detailId, int orderId,
                       int foodId, int quantity) {
        this.detailId = detailId;
        this.orderId = orderId;
        this.foodId = foodId;
        this.quantity = quantity;
    }

    public int getDetailId() {
        return detailId;
    }

    public void setDetailId(int detailId) {
        this.detailId = detailId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
