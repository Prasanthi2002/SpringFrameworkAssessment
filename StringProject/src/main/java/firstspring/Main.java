package firstspring;

import model.Purchase;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = 
            new ClassPathXmlApplicationContext("config/applicationContext.xml");

        Purchase purchase = context.getBean("purchase", Purchase.class);
        purchase.showPurchaseDetails();
    }
}