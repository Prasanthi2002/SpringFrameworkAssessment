package firstspring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp4 {
    public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        LearnerDAO dao = ctx.getBean(LearnerDAO.class);

        Learner l1 = new Learner("Ravi", 85);
        Learner l2 = new Learner("Sneha", 91);
        dao.insert(l1);
        dao.insert(l2);

        dao.fetchAll().forEach(l ->
            System.out.println(l.getId() + " | " + l.getName() + " | " + l.getMarks())
        );
    }
}