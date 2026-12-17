package com.learning.aws_rds;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class Config {

    @Bean
    @ConfigurationProperties("spring.datasource.primary")
    public DataSource primaryDataSource(){
        return new HikariDataSource();
    }

    @Bean
    @ConfigurationProperties("spring.datasource.replica")
    public DataSource readReplicaDataSource(){
        return new HikariDataSource();
    }

    @Bean
    public JdbcTemplate primaryJdbcTemplate(@Qualifier("primaryDataSource") DataSource dataSource) {
        System.out.println("inside primary Jdbc Template : "+ dataSource);
        return new JdbcTemplate(dataSource);
    }

    @Bean
    public JdbcTemplate readReplicaJdbcTemplate(@Qualifier("readReplicaDataSource") DataSource dataSource) {
        System.out.println("inside read Replica Jdbc Template : "+ dataSource);
        return new JdbcTemplate(dataSource);
    }
}
