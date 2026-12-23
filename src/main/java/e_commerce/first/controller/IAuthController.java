package e_commerce.first.controller;

import e_commerce.first.dto.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

public interface IAuthController {


    public DtoRegisterResponse saveUser(DtoRegisterRequest dtoRegisterRequest);

    public DtoLoginResponse loginUser(DtoLoginRequest dtoLoginRequest);

    public DtoLoginResponse refreshToken(DtoRequestRefresh dtoRequestRefresh);

    public ResponseEntity<String> logout(HttpServletRequest request,DtoRequestRefresh dtoRequestRefresh);
}
