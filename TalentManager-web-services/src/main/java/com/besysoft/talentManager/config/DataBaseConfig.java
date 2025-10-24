package com.besysoft.talentManager.config;

import com.besysoft.besyreferences.BesyReferences;
import com.besysoft.besyreferences.entities.Database;
import com.besysoft.besyreferences.exception.BesyReferencesException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Configuration
public class DataBaseConfig {
    Logger logger = LoggerFactory.getLogger(DataBaseConfig.class) ;

    @ConfigurationProperties(prefix = "spring.datasource")
    @Bean("dataSource")
    @Primary
    public DataSource getDataSource() {
        logger.info("getDataSource bean......");
        BesyReferences besyReferences = new BesyReferences();
        DataSource dataSource = null;
        try {
            Database database = (Database) besyReferences.getExternalResource("talentManager-database");
            Class.forName(database.getDriver());
            dataSource = database.getDataSource();
            logger.info("Connecting to database: " + database.getUrl());
        } catch (BesyReferencesException e) {
            logger.error("Se produjo un error consultando BesyReferences", e);
        } catch (ClassNotFoundException e) {
            logger.error("Error en la inicialización de la base de datos", e);
        }
        return dataSource;

    }
}