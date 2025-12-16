package pro.example.studentapp.repository;

import  pro.example.studentapp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CourseRepository extends JpaRepository<Course, Integer> {}