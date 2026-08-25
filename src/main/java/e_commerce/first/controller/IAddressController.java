package e_commerce.first.controller;

import e_commerce.first.dto.addressDto.DtoAddressRequest;
import e_commerce.first.dto.addressDto.DtoAddressResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IAddressController {

    public DtoAddressResponse saveAddress(Authentication authentication, DtoAddressRequest request);

    public List<DtoAddressResponse> getAllAddresses(Authentication authentication);

    public DtoAddressResponse updateAddress(Authentication authentication, Long id, DtoAddressRequest request);

    public DtoAddressResponse getByIdAddresses(Authentication authentication, Long id);

    public ResponseEntity<?> deleteAddress(Authentication authentication, Long id);
}
