package e_commerce.first.service.impl;


import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageRequest;
import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageResponse;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.ProductImages;
import e_commerce.first.model.Products;
import e_commerce.first.repository.ProductsImageRepository;
import e_commerce.first.repository.ProductsRepository;
import e_commerce.first.service.IProductsImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductsImagesServiceImpl implements IProductsImageService {

    @Autowired
    private ProductsImageRepository repository;

    @Autowired
    private ProductsRepository productsRepository;

    @Override
    public DtoProductsImageResponse saveProductsImages(Long id, DtoProductsImageRequest request) {

        DtoProductsImageResponse response = new DtoProductsImageResponse();

        ProductImages productImages = new ProductImages();

         Products products  = productsRepository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.PRODUCT_NOT_FOUND,null)));

         if(Boolean.TRUE.equals(request.getIsPrimary())) {

             List<ProductImages> existingImages = repository.findByProductsId(id);

             for (ProductImages productImagesDb : existingImages) {

                 if(productImagesDb.getIsPrimary()){

                     productImagesDb.setIsPrimary(false);

                     repository.save(productImagesDb);
                 }

             }

         }
        if(request.getUrl() != null) {
            productImages.setUrl(request.getUrl());
        }
        if (request.getIsPrimary() != null) {
            productImages.setIsPrimary(request.getIsPrimary());
        }

        productImages.setProducts(products);

        ProductImages productImagesDb = repository.save(productImages);

        response.setId(productImagesDb.getId());
        response.setUrl(productImagesDb.getUrl());
        response.setIsPrimary(productImagesDb.getIsPrimary());


        return response;
    }

    @Override
    public void deleteImages(Long productsId, Long imageId) {

        productsRepository.findById(productsId)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.PRODUCT_NOT_FOUND,null)));

        if(!repository.existsByProductsIdAndId(productsId,imageId)){
            throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,null));
        }

        repository.deleteById(imageId);

    }
}
