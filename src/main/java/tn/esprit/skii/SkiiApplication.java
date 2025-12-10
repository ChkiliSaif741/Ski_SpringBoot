package tn.esprit.skii;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class SkiiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SkiiApplication.class, args);
    }

}
