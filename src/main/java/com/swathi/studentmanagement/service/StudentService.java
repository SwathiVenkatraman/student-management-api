package com.swathi.studentmanagement.service;

import com.swathi.studentmanagement.exception.StudentNotFoundException;
import com.swathi.studentmanagement.model.Student;
import com.swathi.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor injection (best practice over @Autowired)
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // GET all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // GET student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // POST - Create new student
    public Student createStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists: " + student.getEmail());
        }
        return studentRepository.save(student);
    }

    // PUT - Update existing student
    public Student updateStudent(Long id, Student updatedData) {
        Student existing = getStudentById(id); // throws 404 if not found

        existing.setName(updatedData.getName());
        existing.setEmail(updatedData.getEmail());
        existing.setDepartment(updatedData.getDepartment());
        existing.setCgpa(updatedData.getCgpa());

        return studentRepository.save(existing);
    }

    // DELETE student by ID
    public void deleteStudent(Long id) {
        Student existing = getStudentById(id); // throws 404 if not found
        studentRepository.delete(existing);
    }

}
