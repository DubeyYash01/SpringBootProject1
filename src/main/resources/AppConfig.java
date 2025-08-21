// In file: src/main/java/com/example/springboot_project/config/AppConfig.java

import com.example.springboot_project.bean.UserConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public UserConfig userConfigBean() {
        UserConfig user = new UserConfig();
        user.setName("Yash");
        user.setClassName("DemoClass");
        return user;
    }
}