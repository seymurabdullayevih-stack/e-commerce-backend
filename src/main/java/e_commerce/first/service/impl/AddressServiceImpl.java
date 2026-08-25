package e_commerce.first.service.impl;

import e_commerce.first.dto.addressDto.DtoAddressRequest;
import e_commerce.first.dto.addressDto.DtoAddressResponse;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.Addresses;
import e_commerce.first.model.User;
import e_commerce.first.repository.AddressRepository;
import e_commerce.first.repository.UserRepository;
import e_commerce.first.service.IAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressServiceImpl implements IAddressService {

    @Autowired
    private AddressRepository repository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public DtoAddressResponse saveAddress(String userName, DtoAddressRequest request) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        Addresses addresses = new Addresses();
        addresses.setUsers(user);
        addresses.setCity(request.getCity());
        addresses.setCountry(request.getCountry());
        addresses.setIsDefault(request.getIsDefault());
        addresses.setStreet(request.getStreet());

        Addresses adressesDb = repository.save(addresses);

        DtoAddressResponse response = new DtoAddressResponse();
        response.setId(adressesDb.getId());
        response.setCity(adressesDb.getCity());
        response.setCountry(adressesDb.getCountry());
        response.setStreet(adressesDb.getStreet());
        response.setIsDefault(adressesDb.getIsDefault());




        return response;
    }

    @Override
    public List<DtoAddressResponse> getAllAddresses(String userName) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        List<Addresses> addressesList = repository.findByUsersId(user.getId());

        List<DtoAddressResponse> responses = new ArrayList<>();

        for (Addresses addresses : addressesList){
            DtoAddressResponse dto = new DtoAddressResponse();

            dto.setId(addresses.getId());
            dto.setCity(addresses.getCity());
            dto.setCountry(addresses.getCountry());
            dto.setStreet(addresses.getStreet());
            dto.setIsDefault(addresses.getIsDefault());

            responses.add(dto);
        }

        return responses;
    }

    @Override
    public DtoAddressResponse updateAddress(String username, Long id, DtoAddressRequest request) {

        User user = userRepository.findByUserName(username)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,username)));

        Addresses addresses = repository.findById(id)
                .orElseThrow(()->new BaseException(new ErrorMessage(MessageType.ADDRESS_NOT_FOUND,id.toString())));

        if(!addresses.getUsers().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        if(request.getCountry() != null){
            addresses.setCountry(request.getCountry());
        }
        if (request.getCity() != null){
            addresses.setCity(request.getCity());
        }
        if (request.getStreet() != null){
            addresses.setStreet(request.getStreet());
        }
        if(request.getIsDefault() != null){
            addresses.setIsDefault(request.getIsDefault());
        }
        Addresses addressesDb = repository.save(addresses);

        // ---------------RESPONSE-------------

        DtoAddressResponse response = new DtoAddressResponse();

        response.setId(addressesDb.getId());
        response.setCountry(addressesDb.getCountry());
        response.setCity(addressesDb.getCity());
        response.setStreet(addressesDb.getStreet());
        response.setIsDefault(addressesDb.getIsDefault());


        return response;
    }

    @Override
    public DtoAddressResponse getByIdAddresses(String userName, Long id) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        Addresses addresses = repository.findById(id)
                .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.ADDRESS_NOT_FOUND,id.toString())));

        if (!addresses.getUsers().getId().equals(user.getId())){
            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        //------RESPONSE----------

        DtoAddressResponse response = new DtoAddressResponse();

        response.setId(addresses.getId());
        response.setCountry(addresses.getCountry());
        response.setCity(addresses.getCity());
        response.setStreet(addresses.getStreet());
        response.setIsDefault(addresses.getIsDefault());


        return response;
    }

    @Override
    public void deleteAddress(String userName,Long id) {

        User user = userRepository.findByUserName(userName)
                        .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,userName)));

        Addresses addresses = repository.findById(id)
                        .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.ADDRESS_NOT_FOUND,id.toString())));

        if (!addresses.getUsers().getId().equals(user.getId())){

            throw new BaseException(new ErrorMessage(MessageType.UNAUTHORIZED,null));
        }

        repository.deleteById(id);

    }
}
