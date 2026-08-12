package co.istad.hom.elearning.features.course;

import co.istad.hom.elearning.features.category.Category;
import co.istad.hom.elearning.features.category.dto.CategoryResponse;
import co.istad.hom.elearning.features.course.dto.CourseResponse;
import co.istad.hom.elearning.features.course.dto.CreateCourseRequest;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-12T11:44:48+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class CourseMapperImpl implements CourseMapper {

    @Override
    public Course mapCreateCourseRequestToCourse(CreateCourseRequest createCourseRequest) {
        if ( createCourseRequest == null ) {
            return null;
        }

        Course course = new Course();

        course.setSlug( createCourseRequest.slug() );
        course.setKeyword( createCourseRequest.keyword() );
        course.setTitle( createCourseRequest.title() );
        course.setDescription( createCourseRequest.description() );
        course.setThumbnail( createCourseRequest.thumbnail() );
        course.setTotalHours( createCourseRequest.totalHours() );
        course.setLevel( createCourseRequest.level() );
        course.setPrice( createCourseRequest.price() );
        course.setDiscountPercent( createCourseRequest.discountPercent() );

        return course;
    }

    @Override
    public CourseResponse mapCourseToCourseResponse(Course course) {
        if ( course == null ) {
            return null;
        }

        String slug = null;
        String keyword = null;
        String title = null;
        String description = null;
        String thumbnail = null;
        Float starRating = null;
        Integer countRating = null;
        Float totalHours = null;
        String level = null;
        BigDecimal price = null;
        Float discountPercent = null;
        LocalDateTime createdAt = null;
        CategoryResponse category = null;
        Boolean isPublished = null;

        slug = course.getSlug();
        keyword = course.getKeyword();
        title = course.getTitle();
        description = course.getDescription();
        thumbnail = course.getThumbnail();
        starRating = course.getStarRating();
        countRating = course.getCountRating();
        totalHours = course.getTotalHours();
        level = course.getLevel();
        price = course.getPrice();
        discountPercent = course.getDiscountPercent();
        createdAt = course.getCreatedAt();
        category = categoryToCategoryResponse( course.getCategory() );
        isPublished = course.getIsPublished();

        LocalDateTime updatedAt = null;
        String instructorName = null;

        CourseResponse courseResponse = new CourseResponse( slug, keyword, title, description, thumbnail, starRating, countRating, totalHours, level, price, discountPercent, createdAt, updatedAt, category, instructorName, isPublished );

        return courseResponse;
    }

    protected CategoryResponse categoryToCategoryResponse(Category category) {
        if ( category == null ) {
            return null;
        }

        Integer id = null;
        String name = null;
        Boolean isDeleted = null;

        id = category.getId();
        name = category.getName();
        isDeleted = category.getIsDeleted();

        CategoryResponse categoryResponse = new CategoryResponse( id, name, isDeleted );

        return categoryResponse;
    }
}
