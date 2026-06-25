package com.alexsilvapro.java_course.entities.enums;

import com.alexsilvapro.java_course.services.OrderService;

public enum OrderStatus {    

    WAITING_PAYMENT(1),
    PAID(2),
    SHIPPED(3),
    DELIVERED(4),
    CANCELED(5);

    private int code;

    private OrderStatus(int code){
        this.code = code;
    }

    public int getCode(){
        return this.code;
    }

    public static OrderStatus valueOf(int code) throws IllegalArgumentException{
        for (OrderStatus value: OrderStatus.values()){

            if (value.getCode() == code){
                return value;
            }
        }

        throw new IllegalArgumentException("Order Status not found");
    }
}
