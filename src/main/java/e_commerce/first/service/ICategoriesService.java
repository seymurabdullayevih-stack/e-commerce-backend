package e_commerce.first.service;

import e_commerce.first.dto.categoriesDto.DtoCategoriesRequest;
import e_commerce.first.dto.categoriesDto.DtoCategoriesResponse;
import e_commerce.first.dto.productsDto.DtoProductSummaryResponse;

import java.util.List;

public interface ICategoriesService {

    public DtoCategoriesResponse postSaveCategories(DtoCategoriesRequest dtoCategoriesRequest);

    public DtoCategoriesResponse updateCategories(Long id, DtoCategoriesRequest dtoCategoriesRequest);

    public void deleteCategories(Long id);

    public List<DtoCategoriesResponse> getAllCategories();

    public List<DtoProductSummaryResponse> getByIdCategoriesAndProducts(Long id);

    public DtoCategoriesResponse getFindByIdCategory(Long id);

    public DtoCategoriesResponse getFindBySlugCategory(String slug);

    public List<DtoCategoriesResponse> getSubCategories(Long id);
}
