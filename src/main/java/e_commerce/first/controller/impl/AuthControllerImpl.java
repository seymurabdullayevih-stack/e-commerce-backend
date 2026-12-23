package e_commerce.first.controller.impl;

import e_commerce.first.controller.IAuthController;
import e_commerce.first.dto.*;
import e_commerce.first.service.IAuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/auth")
public class AuthControllerImpl implements IAuthController {

    @Autowired
    private IAuthService authService;

    @Override
    @PostMapping(path = "/register")
    public DtoRegisterResponse saveUser(@RequestBody @Valid DtoRegisterRequest dtoRegisterRequest) {

        return authService.saveUser(dtoRegisterRequest);
    }

    @Override
    @PostMapping(path = "/login")
    public DtoLoginResponse loginUser(@RequestBody @Valid DtoLoginRequest dtoLoginRequest) {

        return authService.loginUser(dtoLoginRequest);
    }

    @Override
    @PostMapping(path = "/refresh")
    public DtoLoginResponse refreshToken(@RequestBody DtoRequestRefresh dtoRequestRefresh) {

        return authService.refreshToken(dtoRequestRefresh);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request,
                                         @RequestBody DtoRequestRefresh dtoRequestRefresh) {

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body("Token tapılmadı");
        }
        String accessToken = header.substring(7); // "Bearer " hissəsini kəs
        authService.logOut(accessToken,dtoRequestRefresh.getRefreshToken());
        return ResponseEntity.ok("Uğurla çıxış edildi");
    }
}
