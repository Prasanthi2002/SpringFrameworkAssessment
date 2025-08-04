package firstspring;

import org.springframework.context.annotation.*;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
@ComponentScan(basePackages = "firstspring")
public class AppConfig1 {

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3307/springjdbc");
        ds.setUsername("bpdatabase");
        ds.setPassword("Prashu@072002");  // <-- Update this
        return ds;
    }
}
