package com.spring.sms.service;

import com.spring.sms.model.Course;
import com.spring.sms.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repository;

    public Course createCourse(Course course) {
        return repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Course getCourseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Course updateCourse(Long id, Course updated) {
        Course existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(updated.getName());
        existing.setFeeAmount(updated.getFeeAmount());
        return repository.save(existing);
    }

    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }
}
