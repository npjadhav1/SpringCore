package org.example;

import lombok.Data;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@ToString
@Component //stereotype annotation
public class Coarse
{
    @Value("101")
    private int id;

    @Value("java")
    private String name;

    @Value("online")
    private String description;

//    private int id;
//    private String name;
//    private String description;
}
