package com.besysoft.talentManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import com.besysoft.besyentities.apirest.BesyEntitiesApiRestApplication;




@SpringBootApplication(
        excludeName = {
                "besy.commons.jpa.besyentities.customobject.CustomFormViewPersistence"
        }
)
@EntityScan(basePackages = "com.besysoft.talentManager")
@Import({BesyEntitiesApiRestApplication.class})
@ComponentScan(value = {
        "com.besysoft.talentManager",
        "besyscheduler"
})

public class TalentManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run( TalentManagerApplication.class, args);
    }
}
