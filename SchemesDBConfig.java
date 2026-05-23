package com.example.agrocare.config;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.agrocare.repository.schemes", // 👈 Repositories for Schemes
        entityManagerFactoryRef = "schemesEntityManagerFactory",
        transactionManagerRef = "schemesTransactionManager"
)
public class SchemesDBConfig {

    @Bean
    @ConfigurationProperties("spring.datasource.schemes")
    public DataSourceProperties schemesDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource schemesDataSource() {
        return schemesDataSourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean(name = "schemesEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean schemesEntityManagerFactory(
            EntityManagerFactoryBuilder builder) {
        return builder
                .dataSource(schemesDataSource())
                .packages("com.example.agrocare.model.schemes") // 👈 Entities for Schemes
                .persistenceUnit("schemesPU")
                .build();
    }

    @Bean(name = "schemesTransactionManager")
    public PlatformTransactionManager schemesTransactionManager(
            @Qualifier("schemesEntityManagerFactory") LocalContainerEntityManagerFactoryBean emf) {
        return new JpaTransactionManager(emf.getObject());
    }
}