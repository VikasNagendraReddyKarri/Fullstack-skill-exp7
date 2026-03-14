package com.university.courseapi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.university.courseapi.model.Course;

@Service
public class CourseService {

    private List<Course> courses = new ArrayList<>();

    // Add course
    public Course addCourse(Course course) {
        courses.add(course);
        return course;
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return courses;
    }

    // Get course by id
    public Optional<Course> getCourseById(int id) {
        return courses.stream()
                .filter(c -> c.getCourseId() == id)
                .findFirst();
    }

    // Update course
    public boolean updateCourse(int id, Course newCourse) {
        Optional<Course> existing = getCourseById(id);

        if (existing.isPresent()) {
            Course course = existing.get();
            course.setTitle(newCourse.getTitle());
            course.setDuration(newCourse.getDuration());
            course.setFee(newCourse.getFee());
            return true;
        }

        return false;
    }

    // Delete course
    public boolean deleteCourse(int id) {
        Optional<Course> course = getCourseById(id);

        if (course.isPresent()) {
            courses.remove(course.get());
            return true;
        }

        return false;
    }

    // Search by title
    public List<Course> searchByTitle(String title) {

        List<Course> result = new ArrayList<>();

        for (Course c : courses) {
            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(c);
            }
        }

        return result;
    }
}
