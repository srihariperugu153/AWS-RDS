package com.learning.aws_rds.repository;

import com.learning.aws_rds.dtos.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    @Autowired
    @Qualifier("primaryJdbcTemplate")
    private JdbcTemplate primaryJdbcTemplate;

    @Autowired
    @Qualifier("readReplicaJdbcTemplate")
    private JdbcTemplate readJdbcTemplate;

    public List<Student> getAllStudents(){

        String sql = "SELECT id,name FROM student";
        RowMapper<Student> rowMapper = new DataClassRowMapper<>(Student.class);
        readJdbcTemplate.query(sql, rowMapper);
        List<Student> studentList = readJdbcTemplate.query(sql, rowMapper);
        return studentList;
    }

    public int saveStudent(int id, String name) {
        String sql = "insert into student (id, name) values (?, ?)";
        int rowNo = primaryJdbcTemplate.update(sql, id, name);
        return rowNo;
    }
}
