package e_commerce.first.service;

import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageRequest;
import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageResponse;

public interface IProductsImageService {


   public DtoProductsImageResponse saveProductsImages(Long id, DtoProductsImageRequest request);

   public void deleteImages(Long productsId, Long imageId);
}
