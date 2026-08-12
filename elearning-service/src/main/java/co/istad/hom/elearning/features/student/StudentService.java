package co.istad.hom.elearning.features.student;

import co.istad.hom.elearning.features.student.dto.StudentProfileResponse;
import co.istad.hom.elearning.features.student.dto.UpdateStudentProfileRequest;

public interface StudentService {

    StudentProfileResponse me();

    StudentProfileResponse updateProfile(UpdateStudentProfileRequest updateStudentProfileRequest);
}
