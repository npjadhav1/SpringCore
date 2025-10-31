package org.example.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Data
public class Coarse
{
    private int id;
    private String name;
    private String description;

}