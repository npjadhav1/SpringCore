package org.example.dao;

import lombok.AllArgsConstructor;
import org.example.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

@AllArgsConstructor
@Repository
public class StudentDao
{
    private JdbcTemplate jdbcTemplate;

    public void add(Student student)
    {
        String sql = "insert into studinfo1(id, name, email, address) values(?,?,?,?)";

        //jdbcTemplate.update(sql,student.getId(),student.getName(),student.getEmail(), student.getAddress());

        PreparedStatementSetter preparedStatementSetter = pss ->{
            pss.setLong(1,student.getId());
            pss.setString(2,student.getName());
            pss.setString(3,student.getEmail());
            pss.setString(4,student.getAddress());
        };
        jdbcTemplate.update(sql,preparedStatementSetter);

        System.out.println("student added to database");
    }
}
