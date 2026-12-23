package e_commerce.first.service;

import e_commerce.first.dto.*;

public interface IAuthService {

    public DtoRegisterResponse saveUser(DtoRegisterRequest dtoRegisterRequest);

    public DtoLoginResponse loginUser(DtoLoginRequest dtoLoginRequest);

    public DtoLoginResponse refreshToken(DtoRequestRefresh dtoRequestRefresh);

    public void logOut(String accessToken, String refreshToken);


}
