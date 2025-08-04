package firstspring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp5 {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        ShoppingService service = context.getBean("shoppingService", ShoppingService.class);

        service.addToCart("Laptop");

        try {
            service.makePayment(0); // This will trigger exception advice
        } catch (Exception e) {
            // Exception already logged by aspect
        }

        service.placeOrder();
    }
}