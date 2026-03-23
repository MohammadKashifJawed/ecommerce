package com.kashif.ecommerce.mapper;

import com.kashif.ecommerce.domain.entity.Category;
import com.kashif.ecommerce.dto.request.CategoryRequest;
import com.kashif.ecommerce.dto.response.CategoryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "products", ignore = true)
    Category categoryRequestToCategory(CategoryRequest request);

    CategoryResponse categoryToCategoryResponse(Category category);

    List<CategoryResponse> categoryListToCategoryResponseList(List<Category> categories);
}
