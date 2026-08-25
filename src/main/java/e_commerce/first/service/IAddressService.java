package e_commerce.first.service;

import e_commerce.first.dto.addressDto.DtoAddressRequest;
import e_commerce.first.dto.addressDto.DtoAddressResponse;

import java.util.List;

public interface IAddressService {


    public DtoAddressResponse saveAddress(String userName, DtoAddressRequest request);

    public List<DtoAddressResponse> getAllAddresses(String userName);

    public DtoAddressResponse updateAddress(String username,Long id, DtoAddressRequest request);

    public DtoAddressResponse getByIdAddresses(String userName,Long id);

    public void deleteAddress(String userName,Long id);
}
