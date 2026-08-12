package co.istad.hom.elearning.features.student;

import co.istad.hom.elearning.features.student.dto.UpdateStudentProfileRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-12T11:44:48+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class StudentProfileMapperImpl extends StudentProfileMapper {

    @Override
    void mapUpdateStudentProfileRequestToStudentProfile(UpdateStudentProfileRequest updateStudentProfileRequest, StudentProfile studentProfile) {
        if ( updateStudentProfileRequest == null ) {
            return;
        }

        if ( updateStudentProfileRequest.profilePicture() != null ) {
            studentProfile.setProfilePicture( updateStudentProfileRequest.profilePicture() );
        }
        if ( updateStudentProfileRequest.university() != null ) {
            studentProfile.setUniversity( updateStudentProfileRequest.university() );
        }
        if ( updateStudentProfileRequest.major() != null ) {
            studentProfile.setMajor( updateStudentProfileRequest.major() );
        }
        if ( updateStudentProfileRequest.phoneNumber() != null ) {
            studentProfile.setPhoneNumber( updateStudentProfileRequest.phoneNumber() );
        }
        if ( updateStudentProfileRequest.githubLink() != null ) {
            studentProfile.setGithubLink( updateStudentProfileRequest.githubLink() );
        }
        if ( updateStudentProfileRequest.facebookLink() != null ) {
            studentProfile.setFacebookLink( updateStudentProfileRequest.facebookLink() );
        }
    }
}
