package firstspring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.*;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

@Repository
public class LearnerDAOImpl implements LearnerDAO {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public LearnerDAOImpl(javax.sql.DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    private RowMapper<Learner> mapper = (ResultSet rs, int rowNum) -> {
        Learner l = new Learner();
        l.setId(rs.getInt("id"));
        l.setName(rs.getString("name"));
        l.setMarks(rs.getInt("marks"));
        return l;
    };

    public void insert(Learner l) {
        jdbcTemplate.update("INSERT INTO learner (name, marks) VALUES (?, ?)", l.getName(), l.getMarks());
    }

    public List<Learner> fetchAll() {
        return jdbcTemplate.query("SELECT * FROM learner", mapper);
    }
}