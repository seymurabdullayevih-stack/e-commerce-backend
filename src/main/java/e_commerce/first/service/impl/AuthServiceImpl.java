package e_commerce.first.service.impl;

import e_commerce.first.dto.*;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.jwt.JwtService;
import e_commerce.first.model.BlacklistedToken;
import e_commerce.first.model.User;
import e_commerce.first.model.enums.Role;
import e_commerce.first.repository.BlackListedtokenRepository;
import e_commerce.first.repository.UserRepository;
import e_commerce.first.service.IAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements IAuthService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private BlackListedtokenRepository blackListedtokenRepository;

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Override
    public DtoRegisterResponse saveUser(DtoRegisterRequest dtoRegisterRequest) {

        Optional<User> userOptional = userRepository.findByUserName(dtoRegisterRequest.getUserName());

        if(userOptional.isPresent()){
            throw new BaseException(new ErrorMessage(MessageType.USERNAME_ALREADY_EXISTS,null));
        }

        DtoRegisterResponse dtoRegisterResponse = new DtoRegisterResponse();

        User user = new User();

        user.setFirstName(dtoRegisterRequest.getFirstName());
        user.setLastName(dtoRegisterRequest.getLastName());
        user.setEmail(dtoRegisterRequest.getEmail());
        user.setPhone(dtoRegisterRequest.getPhone());
        user.setPassword(passwordEncoder.encode(dtoRegisterRequest.getPassword()));
        user.setUserName(dtoRegisterRequest.getUserName());
        user.setRole(Role.USER);

        User users = userRepository.save(user);

        String accessToken = jwtService.generateToken(users);
        String refreshToken = jwtService.refreshTokenGenered(users);

        dtoRegisterResponse.setUserName(users.getUsername());
        dtoRegisterResponse.setRefresh(refreshToken);
        dtoRegisterResponse.setAccessToken(accessToken);

        return dtoRegisterResponse;
    }

    @Override
    public DtoLoginResponse loginUser(DtoLoginRequest dtoLoginRequest) {

        DtoLoginResponse response = new DtoLoginResponse();

        try {
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(dtoLoginRequest.getUserName(),dtoLoginRequest.getPassword());

            authenticationProvider.authenticate(authenticationToken);

            User userDb = userRepository.findByUserName(dtoLoginRequest.getUserName())
                    .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,null)));


            String accessToken = jwtService.generateToken(userDb);

            String refreshToken = jwtService.refreshTokenGenered(userDb);

            response.setAccessToken(accessToken);
            response.setRefreshToken(refreshToken);

            return response;


        } catch (Exception e) {
            throw new BaseException(new ErrorMessage(MessageType.INVALID_CREDENTIALS,null));
        }

    }

    @Override
    public DtoLoginResponse refreshToken(DtoRequestRefresh dtoRequestRefresh) {

        DtoLoginResponse response = new DtoLoginResponse();

        String refreshToken = dtoRequestRefresh.getRefreshToken();

        if(!jwtService.isRefreshToken(refreshToken)){

            throw new BaseException(new ErrorMessage(MessageType.INVALID_REFRESH_TOKEN,null));
        }

        if(jwtService.isTokenRefreshExpired(refreshToken)){

            throw new BaseException(new ErrorMessage(MessageType.TOKEN_EXPIRED,null));
        }

        if (blackListedtokenRepository.existsByToken(refreshToken)) {
            throw new BaseException(new ErrorMessage(MessageType.INVALID_REFRESH_TOKEN, null));
        }

        String userName = jwtService.getUserNameByTokenRefresh(refreshToken);

        User userDb = userRepository.findByUserName(userName)
                .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,null)));

        String newRefreshToken = jwtService.refreshTokenGenered(userDb);

        String newAccesstoken = jwtService.generateToken(userDb);

        response.setAccessToken(newAccesstoken);

        response.setRefreshToken(newRefreshToken);

        return response;
    }

    @Override
    public void logOut(String accessToken, String refreshToken) {
        BlacklistedToken blacklistedAccessToken = new BlacklistedToken();

        blacklistedAccessToken.setToken(accessToken);

        blackListedtokenRepository.save(blacklistedAccessToken);


        BlacklistedToken blacklistedRefreshToken = new BlacklistedToken();
        blacklistedRefreshToken.setToken(refreshToken);

        blackListedtokenRepository.save(blacklistedRefreshToken);

    }
}
