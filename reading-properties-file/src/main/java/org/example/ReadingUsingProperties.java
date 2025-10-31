package org.example;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Properties;

public class ReadingUsingProperties
{
    public static void main(String[] args) throws IOException {
        File file = new File("D:\\JavaProgram\\Spring\\reading-properties-file\\src\\main\\resources\\application.properties");
        FileInputStream fis = new FileInputStream(file);

        Properties properties = new Properties();
        properties.load(fis);
        fis.close();
        System.out.println(properties);

        //for specific one property
        System.out.println("username:"+properties.getProperty("username"));
    }
}
