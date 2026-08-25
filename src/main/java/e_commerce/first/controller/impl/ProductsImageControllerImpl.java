package e_commerce.first.controller.impl;

import e_commerce.first.controller.IProductsImageController;
import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageRequest;
import e_commerce.first.dto.ProductsIamgeDto.DtoProductsImageResponse;
import e_commerce.first.service.IProductsImageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/v1")
public class ProductsImageControllerImpl implements IProductsImageController {

    @Autowired
    private IProductsImageService service;

    @Override
    @PostMapping(path = "/admin/products/{id}/images")
    public DtoProductsImageResponse saveProductsImages(@PathVariable(name = "id") Long id,
                                                       @RequestBody @Valid DtoProductsImageRequest request) {


        return service.saveProductsImages(id,request);
    }

    @Override
    @DeleteMapping(path = "/admin/products/{productsId}/images/{imagesId}")
    public ResponseEntity<?> deleteImages(@PathVariable(name = "productsId") Long productsId,
                                       @PathVariable(name = "imagesId") Long imageId) {

        service.deleteImages(productsId,imageId);


        return ResponseEntity.ok("images successfully deleted");
    }
}
