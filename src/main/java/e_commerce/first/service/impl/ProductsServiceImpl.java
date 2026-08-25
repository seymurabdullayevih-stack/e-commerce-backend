package e_commerce.first.service.impl;
import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageResponse;
import e_commerce.first.dto.productsDto.*;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.Categories;
import e_commerce.first.model.ProductImages;
import e_commerce.first.model.Products;
import e_commerce.first.repository.CategoriesRepository;
import e_commerce.first.repository.ProductsRepository;
import e_commerce.first.service.IProductsService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Service
public class ProductsServiceImpl implements IProductsService {

    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private CategoriesRepository categoriesRepository;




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
        while (productsRepository.existsBySlug(slug)) {
            slug = baseSlug + "-" + count; // "kisi-geyimi-1"
            count++;                        // növbəti dəfə "kisi-geyimi-2" olacaq
        }

        // Unikal slug qaytarılır
        return slug;
    }



    @Override
    public DtoProductResponse saveProducts(DtoProductRequest request) {

        Products products = new Products();

        DtoProductResponse response = new DtoProductResponse();

        Categories categories = categoriesRepository.findById(request.getCategoryId())
                        .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.CATEGORY_NOT_FOUND,null)));



        products.setCategories(categories);
        products.setName(request.getName());
        products.setDescription(request.getDescription());
        products.setPrice(request.getPrice());
        products.setIsActive(request.getIsActive());
        products.setStockQuantity(request.getStockQuantity());
        products.setSlug(generateSlug(request.getName()));
        if(request.getImageUrl() != null){
            ProductImages productImages = new ProductImages();
            productImages.setUrl(request.getImageUrl());
            productImages.setIsPrimary(true);
            productImages.setProducts(products);

            products.setProductImages(List.of(productImages));
        }

        Products productsDb =  productsRepository.save(products);

        response.setId(productsDb.getId());
        response.setName(productsDb.getName());
        response.setPrice(productsDb.getPrice());
        response.setCategoryId(productsDb.getCategories().getId());

        if(request.getImageUrl() != null) {
            List<DtoProductsImageResponse> images = productsDb.getProductImages()
                    .stream()
                    .map(image -> {
                        DtoProductsImageResponse dto = new DtoProductsImageResponse();
                        dto.setId(image.getId());
                        dto.setIsPrimary(image.getIsPrimary());
                        dto.setUrl(image.getUrl());

                        return dto;
                    })
                    .collect(Collectors.toList());
        response.setImages(images);
        }
        response.setDescription(productsDb.getDescription());
        response.setStockQuantity(productsDb.getStockQuantity());
        response.setIsActive(productsDb.getIsActive());
        response.setSlug(productsDb.getSlug());


        return response;
    }

    @Override
    public DtoProductUpdateResponse updateProducts(Long id, DtoProductUpdateRequest request) {

        DtoProductUpdateResponse response = new DtoProductUpdateResponse();

        Products products = productsRepository.findById(id)
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.PRODUCT_NOT_FOUND,null)));

        if (request.getCategoryId() != null) {

            Categories categories = categoriesRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.CATEGORY_NOT_FOUND, null)));
            
            products.setCategories(categories);
        }

        if(request.getName() != null){
            products.setName(request.getName());
        }
        if (request.getPrice() != null){
            products.setPrice(request.getPrice());
        }
        if (request.getStockQuantity() != null){
            products.setStockQuantity(request.getStockQuantity());
        }
        if(request.getIsActive() != null){
            products.setIsActive(request.getIsActive());
        }
        if (request.getDescription() != null){
            products.setDescription(request.getDescription());
        }
        products.setSlug(generateSlug(request.getName()));

        Products productsDb = productsRepository.save(products);

        response.setId(products.getId());
        response.setName(products.getName());
        response.setDescription(products.getDescription());
        response.setPrice(productsDb.getPrice());
        response.setIsActive(productsDb.getIsActive());
        response.setCategoryId(productsDb.getCategories().getId());
        response.setStockQuantity(productsDb.getStockQuantity());
        response.setSlug(productsDb.getSlug());


        return response;
    }

    @Override
    public void deleteProducts(Long id) {

        productsRepository.deleteById(id);

    }


    @Override
    public DtoProductsResponseId getProductsById(Long id) {

        DtoProductsResponseId response = new DtoProductsResponseId();

        Products products = productsRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.PRODUCT_NOT_FOUND,null)));

        response.setId(products.getId());
        response.setName(products.getName());
        response.setSlug(products.getSlug());
        response.setPrice(products.getPrice());
        response.setStockQuantity(products.getStockQuantity());
        response.setCategoryId(products.getCategories().getId());
        response.setPrice(products.getPrice());
        response.setDescription(products.getDescription());

        List<ProductImages> productImagesDb = products.getProductImages();

        List<DtoProductsImageResponse> imageResponses = new ArrayList<>();

        if(productImagesDb != null){
            for(ProductImages productImages : productImagesDb){

                DtoProductsImageResponse dto = new DtoProductsImageResponse();

                dto.setId(productImages.getId());
                dto.setUrl(productImages.getUrl());
                dto.setIsPrimary(productImages.getIsPrimary());

                imageResponses.add(dto);

            }
        }

        response.setImages(imageResponses);


        return response;
    }

    @Override
    public DtoProductsResponseId getProductsBySlug(String slug) {

        DtoProductsResponseId response = new DtoProductsResponseId();

        Products products = productsRepository.findBySlug(slug)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.PRODUCT_NOT_FOUND,slug)));

        response.setId(products.getId());
        response.setName(products.getName());
        response.setSlug(products.getSlug());
        response.setStockQuantity(products.getStockQuantity());
        response.setPrice(products.getPrice());
        response.setCategoryId(products.getCategories().getId());
        response.setIsActive(products.getIsActive());
        response.setDescription(products.getDescription());

        List<ProductImages> productImagesDb = products.getProductImages();

        List<DtoProductsImageResponse> imageResponses = new ArrayList<>();

        if(productImagesDb != null){
            for(ProductImages images : productImagesDb){
                DtoProductsImageResponse dto = new DtoProductsImageResponse();

                dto.setId(images.getId());
                dto.setUrl(images.getUrl());
                dto.setIsPrimary(images.getIsPrimary());

                imageResponses.add(dto);
            }
        }
        response.setImages(imageResponses);

        return response;
    }


    private DtoProductSummaryResponse convertToDto(Products products) {
        DtoProductSummaryResponse dto = new DtoProductSummaryResponse();
        dto.setId(products.getId());
        dto.setName(products.getName());
        dto.setPrice(products.getPrice());
        dto.setSlug(products.getSlug());
        dto.setStockQuantity(products.getStockQuantity());
        dto.setCategoryName(products.getCategories().getName());

        // primaryImage
        String primaryImage = products.getProductImages() != null
                ? products.getProductImages().stream()
                .filter(image -> image.getIsPrimary())
                .map(image -> image.getUrl())
                .findFirst()
                .orElse(null)
                : null;
        dto.setPrimaryImage(primaryImage);

        return dto;
    }

    @Override
    public Page<DtoProductSummaryResponse> getAllProducts(String search, Long categoryId,
                                                          BigDecimal minPrice, BigDecimal maxPrice,int page,int size) {

        Pageable pageable = PageRequest.of(page,size);

        List<Products> productsList = productsRepository.findAll();

        List<DtoProductSummaryResponse> filtered = productsList.stream()
                .filter(p -> search == null
                        || p.getName().toLowerCase().contains(search.toLowerCase()))
                .filter(p -> categoryId == null
                        || p.getCategories().getId().equals(categoryId))
                .filter(p -> minPrice == null
                        || p.getPrice().compareTo(minPrice) >= 0)
                .filter(p -> maxPrice == null
                        || p.getPrice().compareTo(maxPrice) <= 0)
                .map(p -> convertToDto(p))
                .collect(Collectors.toList());

        // Pagination tətbiq et
        int start = page * size;
        int end = Math.min(start + size, filtered.size());

        // Əgər start filtered.size()-dən böyükdürsə boş list qaytar
        if (start >= filtered.size()) {
            return new PageImpl<>(new ArrayList<>(), pageable, filtered.size());
        }

        // Filter edilmiş list-dən yalnız həmin səhifənin məhsullarını kəs
        // Məsələn: page=1, size=20 → start=20, end=40 → 21-40-cı məhsullar
        List<DtoProductSummaryResponse> pageContent = filtered.subList(start, end);

        // PageImpl → List-i Page-ə çevirir
        // 1-ci arqument: həmin səhifənin məhsulları
        // 2-ci arqument: pageable (page, size məlumatları)
        // 3-cü arqument: ümumi məhsul sayı (totalElements üçün)
        return new PageImpl<>(pageContent, pageable, filtered.size());
    }
}
