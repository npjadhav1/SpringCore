package org.example.dao;

import org.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.util.List;

@Repository
public class StudentDao
{
    private JdbcTemplate jdbcTemplate;

    @Autowired // This annotation is crucial for dependency injection
    public StudentDao(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void add(Student student)
    {
        String sql = "insert into studinfo(id,name,age,dept) values(?,?,?,?)";

        PreparedStatementSetter preparedStatementSetter = pss ->
        {
            pss.setInt(1,student.getId());
            pss.setString(2,student.getName());
            pss.setInt(3,student.getAge());
            pss.setString(4,student.getDept());
        };
        jdbcTemplate.update(sql,preparedStatementSetter);

        System.out.println("student added to database");
    }
    public void update(Student student) {
        String sql = "update studinfo set name = ?, age = ?,dept = ? where id = ?";

        PreparedStatementSetter preparedStatementSetter = pss ->
        {
            pss.setString(1, student.getName());
            pss.setInt(2, student.getAge());
            pss.setString(3, student.getDept());
            pss.setInt(4, student.getId());
        };
        jdbcTemplate.update(sql, preparedStatementSetter);

        System.out.println("student updated to database");
    }

    public void delete(int id)
    {
        String sql = "delete from studinfo where id = ?";
        jdbcTemplate.update(sql,id);
        System.out.println("student deleted successfully");
    }

    public Student getByIdname(int id)
    {
        String sql = "select * from studinfo where id = "+id;
        Student student = jdbcTemplate.queryForObject(sql,Student.class);
        return student;
    }

    public List<Student> getAll()
    {
        String sql = "select * from studinfo";
        return null;
    }
}
