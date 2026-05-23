package com.example.agrocare.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;

import javax.sql.DataSource;
import java.util.HashMap;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.agrocare.repository.marketprice", // Repos for MarketPrice
        entityManagerFactoryRef = "marketPriceEntityManager",
        transactionManagerRef = "marketPriceTransactionManager"
)
public class MarketPriceDBConfig {

    @Bean
    public DataSource marketPriceDataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/marketpricedb");
        dataSource.setUsername("root");
        dataSource.setPassword("yourpassword");
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        return dataSource;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean marketPriceEntityManager(
            EntityManagerFactoryBuilder builder,
            @Qualifier("marketPriceDataSource") DataSource dataSource
    ) {
        return builder
                .dataSource(dataSource)
                .packages("com.example.agrocare.model") // entities used in this DB
                .persistenceUnit("marketPrice")
                .build();
    }

    @Bean
    public JpaTransactionManager marketPriceTransactionManager(
            @Qualifier("marketPriceEntityManager") LocalContainerEntityManagerFactoryBean entityManager
    ) {
        return new JpaTransactionManager(entityManager.getObject());
    }
}