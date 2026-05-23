package com.snpsu.StudentManagementCRUD;
import org.springframework.stereotype.Service;
import java.util.List;
// This class will handle partially all the crud operations
@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll(); // Same as -> SELECT * FROM student;
    }


    // Fetch the sy his/her id
    public Student getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // This metod  will save the student into the database
    public void save(Student student){
        repo.save(student);
    }
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
