package com.example.lab_2.config;

import com.example.jooq.tables.daos.EmployeeDao;
import com.example.jooq.tables.daos.OrganizationDao;
import org.jooq.DSLContext;
import org.jooq.SQLDialect;
import org.jooq.impl.DSL;
import org.jooq.impl.DefaultConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class BeanConfig {

    @Bean
    public org.jooq.Configuration configuration(DataSource dataSource) {
        org.jooq.Configuration configuration = new DefaultConfiguration();
        configuration.set(dataSource);
        configuration.set(SQLDialect.POSTGRES);
        return configuration;
    }

    @Bean
    public EmployeeDao employeeDao(org.jooq.Configuration configuration) {
        return new EmployeeDao(configuration);
    }

    @Bean
    public OrganizationDao organizationDao(org.jooq.Configuration configuration) {
        return new OrganizationDao(configuration);
    }

    @Bean
    public DSLContext dslContext(org.jooq.Configuration configuration) {
        return DSL.using(configuration);
    }
}
