package com.desafiodevsuperior.desafio_um;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.desafiodevsuperior.desafio_um.entities.Order;
import com.desafiodevsuperior.desafio_um.services.OrderService;

@SpringBootApplication
public class DesafioUmApplication implements CommandLineRunner {
	
	
	@Autowired
    private OrderService orderService;
	
	public static void main(String[] args) {
		SpringApplication.run(DesafioUmApplication.class, args);
	}

	@Override
    public void run(String... args) throws Exception {

        Order order = new Order(1034, 150.0, 20.0);

        double total = orderService.total(order);

        System.out.println("Código do pedido " + order.getCode());
        System.out.printf("Valor total: R$ %.2f%n", total);
    }

}
