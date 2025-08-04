package firstspring;

import java.util.List;

public interface LearnerDAO {
    void insert(Learner l);
    List<Learner> fetchAll();
}