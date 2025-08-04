package firstspring;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:datafile.properties")
@ComponentScan(basePackages = "firstspring")
public class AppConfig {
}