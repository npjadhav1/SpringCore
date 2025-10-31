package org.example;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//it replaces xml file
@Configuration
@ComponentScan(basePackages = {"org.example"})
public class SpringConfig
{
    @Bean(name = "coarse")
    public Coarse getCoarse() {
        return new Coarse(1,"name","java");
    }
}
