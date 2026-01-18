package com.demo.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.demo.model.Student;

public class StudentService {

    private JdbcTemplate template;

    public StudentService(JdbcTemplate template) {
        this.template = template;
    }

    public void addStudent(Student stu) {
        String sql = "INSERT INTO student (name, email, password, course, mobile_no) VALUES (?,?,?,?,?)";
        template.update(sql,
                stu.getName(),
                stu.getEmail(),
                stu.getPassword(),
                stu.getCourse(),
                stu.getMobile_no());
    }

    public void updateStudent(Student stu) {
        String sql = "UPDATE student SET name=?, email=?, password=?, course=?, mobile_no=? WHERE id=?";
        template.update(sql,
                stu.getName(),
                stu.getEmail(),
                stu.getPassword(),
                stu.getCourse(),
                stu.getMobile_no(),
                stu.getId());
    }

    public List<Student> getAllStudents() {
        return template.query("SELECT * FROM student", new DisplayStudents());
    }

    public Student getStudentById(int id) {
        String sql = "SELECT * FROM student WHERE id=?";
        return template.queryForObject(sql, new DisplayStudents(), id);
    }

    public void deleteStudent(int id) {
        template.update("DELETE FROM student WHERE id=?", id);
    }
    
    

    public Student validate(String email, String password) {
        String sql = "SELECT * FROM student WHERE email=? AND password=?";
        
        Student s = template.query(sql, new DisplayStudents(), email, password).get(0);

        
    	return s; 
    }
    
    
}


class DisplayStudents implements RowMapper<Student> {

    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student student = new Student();
        student.setId(rs.getInt("id"));
        student.setName(rs.getString("name"));
        student.setEmail(rs.getString("email"));
        student.setPassword(rs.getString("password"));
        student.setCourse(rs.getString("course"));
        student.setMobile_no(rs.getLong("mobile_no"));
        return student;
    }
}
