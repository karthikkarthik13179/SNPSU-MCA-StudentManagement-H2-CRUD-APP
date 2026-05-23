package com.snpsu.StudentManagementCRUD;
import org.springframework.data.jpa.repository.JpaRepository;
// Jpa helps to connect to the database & perform operations
public interface StudentRepository extends JpaRepository<Student, Long> {
}
