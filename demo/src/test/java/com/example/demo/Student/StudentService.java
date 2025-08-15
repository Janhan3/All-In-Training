package com.example.demo.Student;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {
    public List<Student> getStudents() {
        return List.of(
                new Student(
                        0L,
                        "Mark Velvet",
                        21,
                        "atTheVelvets@NT.com",
                        LocalDate.of(2000, 7, 3)
                )
        );
    }
}