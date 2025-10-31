package org.example.config;

import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@AllArgsConstructor
@Configuration
@PropertySource("classpath:application.properties")
@ComponentScan(basePackages = {"org.example"})
public class SpringConfiguration
{
    private Environment en;
      @Bean
    public JdbcTemplate jdbcTemplate()
      {
          JdbcTemplate jdbcTemplate = new JdbcTemplate();
          jdbcTemplate.setDataSource(getDataSource());
          return jdbcTemplate;
      }

      @Bean
    public  DataSource getDataSource()
    {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();

//        dataSource.setDriverClassName("org.example.jdbc.Driver");
//        dataSource.setUrl("jdbc:mysql://localhost:3306/spring");
//        dataSource.setUsername("root");
//        dataSource.setPassword("root");

        //reading from properties file
        dataSource.setDriverClassName(en.getProperty("mysql.db.driver.class"));
        //dataSource.setDriverClassName("org.example.jdbc.Driver");
        dataSource.setUrl(en.getProperty("mysql.db.url"));
        dataSource.setUsername(en.getProperty("mysql.db.username"));
        dataSource.setPassword(en.getProperty("mysql.db.password"));


        return dataSource;
    }
}
