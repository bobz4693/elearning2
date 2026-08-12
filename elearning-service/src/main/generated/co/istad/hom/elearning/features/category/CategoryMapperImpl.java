package co.istad.hom.elearning.features.category;

import co.istad.hom.elearning.features.category.dto.CategoryRequest;
import co.istad.hom.elearning.features.category.dto.CategoryResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-12T11:44:48+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category categoryRequestToCategory(CategoryRequest categoryRequest) {
        if ( categoryRequest == null ) {
            return null;
        }

        Category category = new Category();

        category.setName( categoryRequest.name() );
        category.setIsDeleted( categoryRequest.isDeleted() );

        return category;
    }

    @Override
    public CategoryResponse categoryToCategoryResponse(Category category) {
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
