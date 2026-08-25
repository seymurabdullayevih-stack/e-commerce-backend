package e_commerce.first.controller;

import e_commerce.first.dto.userdto.DtoPasswordUser;
import e_commerce.first.dto.userdto.DtoResponseUser;
import e_commerce.first.dto.userdto.DtoUpdateRequestUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IUserController {

    public DtoResponseUser getUserInfoById(Authentication authentication);

    public DtoResponseUser updateUser(Authentication authentication, DtoUpdateRequestUser dtoUpdateRequestUser);

    public ResponseEntity<?> deleteUser(Long id);

    public ResponseEntity<?> updatePassword(Authentication authentication , DtoPasswordUser dtoPasswordUser);

    public List<DtoResponseUser> getAllUser();

    public ResponseEntity<?> deleteAdminUserById(Long id);
}
