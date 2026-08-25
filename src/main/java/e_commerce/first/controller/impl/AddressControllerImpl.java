package e_commerce.first.controller.impl;


import e_commerce.first.controller.IAddressController;
import e_commerce.first.dto.addressDto.DtoAddressRequest;
import e_commerce.first.dto.addressDto.DtoAddressResponse;
import e_commerce.first.service.IAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1")
public class AddressControllerImpl implements IAddressController {

    @Autowired
    private IAddressService service;

    @Override
    @PostMapping(path = "/addresses")
    public DtoAddressResponse saveAddress(Authentication authentication,
                                          @RequestBody DtoAddressRequest request) {

        String userName = authentication.getName();

        return service.saveAddress(userName,request);
    }

    @Override
    @GetMapping(path = "/addresses")
    public List<DtoAddressResponse> getAllAddresses(Authentication authentication) {

        String userName = authentication.getName();

        return service.getAllAddresses(userName);
    }

    @Override
    @PatchMapping(path = "/addresses/{id}")
    public DtoAddressResponse updateAddress(Authentication authentication,
                                            @PathVariable Long id,
                                            @RequestBody DtoAddressRequest request) {

        String userName = authentication.getName();

        return service.updateAddress(userName,id,request);
    }

    @Override
    @GetMapping(path = "/addresses/id/{id}")
    public DtoAddressResponse getByIdAddresses(Authentication authentication,
                                               @PathVariable(name = "id") Long id) {
        String userName = authentication.getName();

        return service.getByIdAddresses(userName,id);
    }

    @Override
    @DeleteMapping(path = "/addresses/{id}")
    public ResponseEntity<?> deleteAddress(Authentication authentication,
                                           @PathVariable(name = "id") Long id) {

        String userName = authentication.getName();

        service.deleteAddress(userName,id);

        return ResponseEntity.ok("Addresses successfully deleted!");
    }
}
