package com.codewithkarl.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
//        ConfigurableApplicationContext context =  SpringApplication.run(StoreApplication.class, args);
//        ApplicationContext context =  SpringApplication.run(StoreApplication.class, args);
//        var orderService  = context.getBean(OrderService.class);
//        var orderService2  = context.getBean(OrderService.class);

//        orderService.placeOrder();
//        var notificationManager = context.getBean(NotificationManager.class);
//        notificationManager.sendNotification("This is a Test");

//        var heavyResource = context.getBean(HeavyResource.class);

//        context.close();






        ApplicationContext context =  SpringApplication.run(StoreApplication.class, args);
        var UserService = context.getBean(UserService.class);
        UserService.registerUser( new User(1L, "karl", "1234456", "karl@angelo") );
        UserService.registerUser( new User(1L, "karl", "1234456", "karl@angelo") );
	}

}
