package org.example;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadingsingFileInptStream
{
    public static void main( String[] args ) throws IOException {
        File file = new File("D:\\JavaProgram\\Spring\\reading-properties-file\\src\\main\\resources\\application.properties");
        FileInputStream fis = new FileInputStream(file);
        int read = fis.read();
        while (read != -1)
        {
            System.out.print((char) read);
            read = fis.read();
        }
        fis.close();

    }
}
