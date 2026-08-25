package e_commerce.first.service.impl;

import e_commerce.first.dto.categoriesDto.DtoCategoriesRequest;
import e_commerce.first.dto.categoriesDto.DtoCategoriesResponse;
import e_commerce.first.dto.productsDto.DtoProductResponse;
import e_commerce.first.dto.productsDto.DtoProductSummaryResponse;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.Categories;
import e_commerce.first.model.Products;
import e_commerce.first.repository.CategoriesRepository;
import e_commerce.first.service.ICategoriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class  CategoriesService implements ICategoriesService {

    @Autowired
    private CategoriesRepository categoriesRepository;

    /**
     * Kateqoriya adından URL-ə uyğun slug yaradır.
     * Məsələn: "Kişi Geyimi" → "kisi-geyimi"
     *
     * Əgər eyni slug artıq varsa, sonuna rəqəm əlavə edir:
     * "kisi-geyimi" → "kisi-geyimi-1" → "kisi-geyimi-2"
     */
    private String generateSlug(String name) {

        // 1. Adı kiçik hərflərə çevir: "Kişi Geyimi" → "kişi geyimi"
        // 2. Əvvəl-arxadakı boşluqları sil: "  kişi geyimi  " → "kişi geyimi"
        // 3. Boşluqları tire ilə əvəz et: "kişi geyimi" → "kişi-geyimi"
        // 4. Xüsusi simvolları sil (yalnız hərf, rəqəm və tire qalsın): "kişi-geyimi" → "kisi-geyimi"
        String baseSlug = name.toLowerCase()
                .trim()
                .replace(" ", "-")
                .replaceAll("[^a-z0-9-]", "");

        // Əsas slug-u işlədəcəyik
        String slug = baseSlug;

        // Sayğac — eyni slug varsa "kisi-geyimi-1", "kisi-geyimi-2" kimi artırır
        int count = 1;

        // DB-də bu slug artıq varsa — sonuna rəqəm əlavə et
        while (categoriesRepository.existsBySlug(slug)) {
            slug = baseSlug + "-" + count; // "kisi-geyimi-1"
            count++;                        // növbəti dəfə "kisi-geyimi-2" olacaq
        }

        // Unikal slug qaytarılır
        return slug;
    }


    @Override
    public DtoCategoriesResponse postSaveCategories(DtoCategoriesRequest dtoCategoriesRequest) {

        Categories categories = new Categories();

        DtoCategoriesResponse dtoCategoriesResponse = new DtoCategoriesResponse();

        if(dtoCategoriesRequest.getParentId() != null){

            Categories parent = categoriesRepository.findById(dtoCategoriesRequest.getParentId())
                    .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.CATEGORY_NOT_FOUND,dtoCategoriesRequest.getParentId().toString())));

            categories.setParent(parent);

        }

        categories.setName(dtoCategoriesRequest.getName());
        categories.setSlug(generateSlug(dtoCategoriesRequest.getName()));
        categories.setImageUrl(dtoCategoriesRequest.getImageUrl());
        Categories categoriesDb = categoriesRepository.save(categories);

        dtoCategoriesResponse.setId(categories.getId());
        dtoCategoriesResponse.setName(categoriesDb.getName());
        dtoCategoriesResponse.setImageUrl(categoriesDb.getImageUrl());

        if (categoriesDb != null) {

            dtoCategoriesResponse.setParentId(categoriesDb.getParent().getId());
        }


        return dtoCategoriesResponse;
    }

    @Override
    public DtoCategoriesResponse updateCategories(Long id ,DtoCategoriesRequest dtoCategoriesRequest) {

        Categories categoriesDb = categoriesRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.CATEGORY_NOT_FOUND,null)));

        if(dtoCategoriesRequest.getName() != null){
            categoriesDb.setName(dtoCategoriesRequest.getName());
        }
        if (dtoCategoriesRequest.getImageUrl() != null ){
            categoriesDb.setImageUrl(dtoCategoriesRequest.getImageUrl());
        }
        if (dtoCategoriesRequest.getParentId() != null){
            Categories categories = categoriesRepository.findById(dtoCategoriesRequest.getParentId())
                    .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.CATEGORY_NOT_FOUND,null)));
            categoriesDb.setParent(categories);
        }

        Categories categories = categoriesRepository.save(categoriesDb);

        DtoCategoriesResponse response = new DtoCategoriesResponse();

        response.setName(categories.getName());

        response.setId(categories.getId());

        response.setParentId(categories.getParent().getId());

        response.setImageUrl(categories.getImageUrl());


        return response;
    }

    @Override
    public void deleteCategories(Long id) {
        categoriesRepository.deleteById(id);
    }

    @Override
    public List<DtoCategoriesResponse> getAllCategories() {

       List<Categories>categoriesList = categoriesRepository.findAll();

       List<DtoCategoriesResponse> responses = new ArrayList<>();

       if(categoriesList != null){

           for (Categories categories : categoriesList){

               DtoCategoriesResponse dtoCategoriesResponse = new DtoCategoriesResponse();

               dtoCategoriesResponse.setId(categories.getId());
               dtoCategoriesResponse.setName(categories.getName());
               dtoCategoriesResponse.setSlug(categories.getSlug());
               if(categories.getParent() != null){
               dtoCategoriesResponse.setParentId(categories.getParent().getId());

               }
               dtoCategoriesResponse.setImageUrl(categories.getImageUrl());

               responses.add(dtoCategoriesResponse);
           }
       }
        return responses;
    }

    @Override
    public List<DtoProductSummaryResponse> getByIdCategoriesAndProducts(Long id) {

        List<DtoProductSummaryResponse> response = new ArrayList<>();

        Categories categoriesDb = categoriesRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.CATEGORY_NOT_FOUND,null)));

        List<Products> productsDb = categoriesDb.getProducts();

        if (productsDb != null){

            for (Products products : productsDb){
                DtoProductSummaryResponse response1 = new DtoProductSummaryResponse();
                response1.setId(products.getId());
                response1.setName(products.getName());
                response1.setPrice(products.getPrice());
                response1.setStockQuantity(products.getStockQuantity());
                response1.setSlug(products.getSlug());
                response1.setCategoryName(categoriesDb.getName());

                String primaryIamge = products.getProductImages() != null
                        ?products.getProductImages().stream()
                        .filter(productImages -> productImages.getIsPrimary())
                        .map(productImages -> productImages.getUrl())
                        .findFirst()
                        .orElse(null)
                        :null;
                response1.setPrimaryImage(primaryIamge);

                response.add(response1);
            }
        }
        return response;
    }

    @Override
    public DtoCategoriesResponse getFindByIdCategory(Long id) {

        DtoCategoriesResponse response = new DtoCategoriesResponse();

        Categories categoriesDb = categoriesRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.CATEGORY_NOT_FOUND,id.toString())));

        response.setId(categoriesDb.getId());
        response.setName(categoriesDb.getName());
        response.setImageUrl(categoriesDb.getImageUrl());
        response.setSlug(categoriesDb.getSlug());
        if(categoriesDb.getParent() != null) {
            response.setParentId(categoriesDb.getParent().getId());
        }


        return response;
    }

    @Override
    public DtoCategoriesResponse getFindBySlugCategory(String slug) {

        Categories categories = categoriesRepository.findBySlug(slug)
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.CATEGORY_NOT_FOUND,null)));

        DtoCategoriesResponse response = new DtoCategoriesResponse();

        response.setId(categories.getId());
        response.setName(categories.getName());
        response.setImageUrl(categories.getImageUrl());
        response.setSlug(categories.getSlug());
        if(categories.getParent() != null) {
            response.setParentId(categories.getParent().getId());
        }
        return response;
    }

    @Override
    public List<DtoCategoriesResponse> getSubCategories(Long id) {
        List<Categories> subCategories = categoriesRepository.findByParentId(id);

        List<DtoCategoriesResponse> responses = new ArrayList<>();

        if(subCategories != null){
            for (Categories categories : subCategories){
                DtoCategoriesResponse dto = new DtoCategoriesResponse();
                dto.setId(categories.getId());
                dto.setName(categories.getName());
                dto.setSlug(categories.getSlug());
                if(categories.getParent() != null) {
                    dto.setParentId(categories.getParent().getId());
                }
                dto.setImageUrl(categories.getImageUrl());
                responses.add(dto);
            }
        }
        return responses;
    }
}
