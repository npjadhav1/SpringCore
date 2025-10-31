package org.example.dao;

import org.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;

@Repository
public class StudentDao
{
    @Autowired
    JdbcTemplate jdbcTemplate;

    public void addStudent(Student student)
    {
         String sql = "insert into studInfo(id,name,age,dept)values(?,?,?,?)";

        PreparedStatementSetter preparedStatementSetter = pss -> {
            pss.setInt(1, student.getId());
            pss.setString(2, student.getName());
            pss.setInt(3, student.getAge());
            pss.setString(4, student.getAddress());

        };
        jdbcTemplate.update(sql, preparedStatementSetter);
    }
}
