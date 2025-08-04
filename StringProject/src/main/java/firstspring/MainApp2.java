package firstspring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp2 {
    public static void main(String[] args) {
    	ApplicationContext context = new ClassPathXmlApplicationContext("accountconfig1.xml");
        Account account = context.getBean("accountBean", Account.class);
        account.displayAccountDetails();
    }
}