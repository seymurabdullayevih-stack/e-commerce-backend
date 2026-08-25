package e_commerce.first.controller;

import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageRequest;
import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageResponse;
import org.springframework.http.ResponseEntity;

public interface IProductsImageController {


    public DtoProductsImageResponse saveProductsImages(Long id, DtoProductsImageRequest request);

    public ResponseEntity<?> deleteImages(Long productsId, Long imageId);
}
