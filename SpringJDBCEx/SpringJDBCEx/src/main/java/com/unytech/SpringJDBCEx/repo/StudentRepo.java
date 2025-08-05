package com.unytech.SpringJDBCEx.repo;

import com.unytech.SpringJDBCEx.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {

    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Student st) {

        String sql = "insert into student(id, name, marks) values(?,?,?)";
        int rows =jdbc.update(sql,st.getId(), st.getName(),st.getMarks());
        System.out.println(rows+ "-rows effected");


    }

    public List<Student> findAll() {
//        List<Student> students = new ArrayList<>();
//        return students;

        String sql = "select * from student";


//        RowMapper<Student> mapper = new RowMapper<Student>() {
//            @Override
//            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
//                return null;
//            }
//        };

//        RowMapper<Student> mapper = (rs, rowNum) -> {
//
//                Student s = new Student();
//                s.setId(rs.getInt("id"));
//                s.setName(rs.getString("name"));
//                s.setMarks(rs.getInt("marks"));
//                return s;
//
//        };
        /**--------we integrated the above mapper in jdbc.query() and above RowMapper is functional Interface  --------*/

//        return jdbc.query(sql,mapper);
        return jdbc.query(sql,(rs, rowNum) -> {

            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setMarks(rs.getInt("marks"));
            return s;

        });
    }
}
