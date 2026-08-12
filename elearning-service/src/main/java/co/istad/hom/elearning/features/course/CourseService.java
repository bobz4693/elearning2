package co.istad.hom.elearning.features.course;

import co.istad.hom.elearning.features.course.dto.CourseResponse;
import co.istad.hom.elearning.features.course.dto.CreateCourseRequest;

public interface CourseService {

    // Create a new course
    CourseResponse createCourse(CreateCourseRequest createCourseRequest);

}
