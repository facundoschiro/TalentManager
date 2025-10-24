package com.besysoft.talentManager.config;

import org.eclipse.persistence.config.PersistenceUnitProperties;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.orm.jpa.JpaBaseConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.JpaProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.vendor.AbstractJpaVendorAdapter;
import org.springframework.orm.jpa.vendor.EclipseLinkJpaVendorAdapter;
import org.springframework.transaction.jta.JtaTransactionManager;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;


@Configuration
public class TalentManagerEclipseLinkConfig extends JpaBaseConfiguration {

        protected TalentManagerEclipseLinkConfig(DataSource dataSource,JpaProperties properties,ObjectProvider<JtaTransactionManager> jtaTransactionManagerProvider){
            super(dataSource,properties,jtaTransactionManagerProvider);
        }

        @Override
        protected AbstractJpaVendorAdapter createJpaVendorAdapter(){
            return new EclipseLinkJpaVendorAdapter();
        }

        @Override
        protected Map<String, Object> getVendorProperties(){
                Map<String, Object> properties=new HashMap<>();
                properties.put(PersistenceUnitProperties.WEAVING,"false");
                properties.put(PersistenceUnitProperties.DDL_GENERATION,PersistenceUnitProperties.CREATE_ONLY);
                properties.put(PersistenceUnitProperties.LOGGING_LEVEL,"FINEST");
        return properties;
        }
}
