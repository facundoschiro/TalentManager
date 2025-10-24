package com.besysoft.talentManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import com.besysoft.besyentities.apirest.BesyEntitiesApiRestApplication;
import com.besysoft.besysuite.healthcheck.healthcheckcore.HealthCheckCoreApplication;




@SpringBootApplication
@EntityScan(basePackages = "com.besysoft.talentManager")
@Import({BesyEntitiesApiRestApplication.class,HealthCheckCoreApplication.class})
@ComponentScan( basePackages = {"com.besysoft.talentManager"})
public class TalentManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run( TalentManagerApplication.class, args);
    }
}
