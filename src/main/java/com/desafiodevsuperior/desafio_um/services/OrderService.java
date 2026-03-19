package com.desafiodevsuperior.desafio_um.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.desafiodevsuperior.desafio_um.entities.Order;

@Service
public class OrderService {
	
	@Autowired
    private ShippingService shippingService;

    public double total(Order order) {

        double discountValue = order.getBasic() * order.getDiscount() / 100.0;
        double basicWithDiscount = order.getBasic() - discountValue;

        double shipping = shippingService.shipment(order.getBasic());

        return basicWithDiscount + shipping;
    }
	
	

}
