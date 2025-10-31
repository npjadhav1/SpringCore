package org.example.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Configuration
@ComponentScan(basePackages = {"org.example"})
public class SpringCfg
{
     @Bean
    public JdbcTemplate jdbcTemplate()
     {
         JdbcTemplate jdbcTemplate = new JdbcTemplate();
         return jdbcTemplate;
     }

     @Bean
    public DataSource getDataSource()
     {
         DriverManagerDataSource driverManagerDataSource =
                 new DriverManagerDataSource("jdbc:mysql://localhost:3306/spring",
                         "root",
                         "root");
         return driverManagerDataSource;
     }
}
