package e_commerce.first.service;

import e_commerce.first.dto.userdto.DtoPasswordUser;
import e_commerce.first.dto.userdto.DtoResponseUser;
import e_commerce.first.dto.userdto.DtoUpdateRequestUser;

import java.util.List;

public interface IUserService {

    public DtoResponseUser getUserInfoById(String username);

    public DtoResponseUser updateUser(String userName, DtoUpdateRequestUser dtoUpdateRequestUser);

    public void deleteUser(Long id);

    public void updatePassword(String userName, DtoPasswordUser dtoPasswordUser);

    public List<DtoResponseUser> getAllUser();

    public void deleteAdminUserById(Long id);
}
