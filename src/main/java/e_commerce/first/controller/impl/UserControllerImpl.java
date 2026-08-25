package e_commerce.first.controller.impl;

import e_commerce.first.controller.IUserController;
import e_commerce.first.dto.userdto.DtoPasswordUser;
import e_commerce.first.dto.userdto.DtoResponseUser;
import e_commerce.first.dto.userdto.DtoUpdateRequestUser;
import e_commerce.first.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import software.amazon.awssdk.services.s3.endpoints.internal.Value;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1")
public class UserControllerImpl implements IUserController {

    @Autowired
    private IUserService userService;

    @Override
    @GetMapping(path = "/users/me")
    public DtoResponseUser getUserInfoById(Authentication authentication) {

        String userName = authentication.getName();

        return userService.getUserInfoById(userName);
    }

    @Override
    @PatchMapping(path = "/users/me")
    public DtoResponseUser updateUser(Authentication authentication,
                                      @RequestBody DtoUpdateRequestUser dtoUpdateRequestUser) {

        String userName = authentication.getName();

        return userService.updateUser(userName,dtoUpdateRequestUser);
    }

    @Override
    @DeleteMapping(path = "/users/me/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable(name = "id") Long id) {

        userService.deleteUser(id);
        return ResponseEntity.ok("successfully deleted!");
    }

    @Override
    @PutMapping(path = "/users/me/password" )
    public ResponseEntity<?> updatePassword(Authentication authentication,
                                            @RequestBody DtoPasswordUser dtoPasswordUser) {

        String userName = authentication.getName();

        userService.updatePassword(userName,dtoPasswordUser);

        return ResponseEntity.ok("password successfully updated!");

    }

    @Override
    @GetMapping(path = "/admin/all-users")
    public List<DtoResponseUser> getAllUser() {


        return userService.getAllUser();
    }

    @Override
    @DeleteMapping(path = "/admin/delete-users/{id}")
    public ResponseEntity<?> deleteAdminUserById(@PathVariable(name = "id") Long id) {

        userService.deleteAdminUserById(id);

        return ResponseEntity.ok("User successfully deleted!");
    }
}
