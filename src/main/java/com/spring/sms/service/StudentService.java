package com.spring.sms.service;

import com.spring.sms.model.Course;
import com.spring.sms.model.Student;
import com.spring.sms.repository.CourseRepository;
import com.spring.sms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private CourseRepository courseRepository;

    public Student createStudent(Student student, Long courseId) {
        if (courseId != null) {
            Course course = courseRepository.findById(courseId).orElse(null);
            student.setCourse(course);
        } else {
            student.setCourse(null);
        }
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student updated, Long courseId) {
        Student existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());

        if (courseId != null) {
            Course c = courseRepository.findById(courseId).orElse(null);
            existing.setCourse(c);
        }

        return repository.save(existing);
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
