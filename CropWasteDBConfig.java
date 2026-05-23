package com.example.agrocare.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.orm.jpa.JpaProperties;
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.agrocare.repository.cropwaste", // ✅ cropwaste repositories
        entityManagerFactoryRef = "cropWasteEntityManager",
        transactionManagerRef = "cropWasteTransactionManager"
)
public class CropWasteDBConfig {

    // ✅ Create DataSource for CropWaste
    @Bean(name = "cropWasteDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.cropwaste")
    public DataSource dataSource() {
        return DataSourceBuilder.create().build();
    }

    // ✅ Define EntityManagerFactoryBuilder manually
    @Bean
    public EntityManagerFactoryBuilder entityManagerFactoryBuilder(JpaProperties jpaProperties) {
        return new EntityManagerFactoryBuilder(
                new HibernateJpaVendorAdapter(),
                jpaProperties.getProperties(),
                null   // no customizer
        );
    }
    // ✅ EntityManagerFactory for CropWaste DB
    @Bean(name = "cropWasteEntityManager")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("cropWasteDataSource") DataSource dataSource) {
        return builder
                .dataSource(dataSource)
                .packages("com.example.agrocare.model") // Entities package
                .persistenceUnit("cropWaste")
                .build();
    }

    // ✅ Transaction Manager for CropWaste
    @Bean(name = "cropWasteTransactionManager")
    public PlatformTransactionManager transactionManager(
            @Qualifier("cropWasteEntityManager") LocalContainerEntityManagerFactoryBean entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory.getObject());
    }
}