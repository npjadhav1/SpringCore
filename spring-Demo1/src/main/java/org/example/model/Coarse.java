package org.example.model;
import jdk.jshell.Snippet;
import lombok.*;

@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
@ToString
public class Coarse
{
    private Long id;
    private String name;
    private String des;

    public static Coarse builder()
    {
        return null;
    }

}
