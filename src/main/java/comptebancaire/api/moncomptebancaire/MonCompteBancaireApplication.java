package comptebancaire.api.moncomptebancaire;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
        "comptebancaire.api.moncomptebancaire",
        "controller",          // ✅ juste "controller" sans ".CompteBancaire"
        "service",
        "repository",
        "model",
        "DTo"
})
@EnableJpaRepositories(basePackages = "repository")
@EntityScan(basePackages = "model")
public class MonCompteBancaireApplication {

    public static void main(String[] args) {
        SpringApplication.run(MonCompteBancaireApplication.class, args);
    }
}