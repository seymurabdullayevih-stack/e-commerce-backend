package e_commerce.first.service.impl;

import e_commerce.first.dto.userdto.DtoPasswordUser;
import e_commerce.first.dto.userdto.DtoResponseUser;
import e_commerce.first.dto.userdto.DtoUpdateRequestUser;
import e_commerce.first.exception.BaseException;
import e_commerce.first.exception.ErrorMessage;
import e_commerce.first.exception.MessageType;
import e_commerce.first.model.User;
import e_commerce.first.repository.UserRepository;
import e_commerce.first.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public DtoResponseUser  getUserInfoById(String username) {

        DtoResponseUser dtoResponseUser = new DtoResponseUser();

        Optional<User> userOptional = userRepository.findByUserName(username);

        if (userOptional.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,null));
        }

        User userDb = userOptional.get();

        dtoResponseUser.setId(userDb.getId());
        dtoResponseUser.setFirstName(userDb.getFirstName());
        dtoResponseUser.setLastName(userDb.getLastName());
        dtoResponseUser.setUserName(userDb.getUsername());
        dtoResponseUser.setEmail(userDb.getEmail());
        dtoResponseUser.setPhone(userDb.getPhone());

        return dtoResponseUser;
    }


    // ---------- UPDATE USER -----------
    @Override
    public DtoResponseUser updateUser(String userName, DtoUpdateRequestUser dtoUpdateRequestUser) {

        User user = userRepository.findByUserName(userName)
                .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND, null)));

        if(dtoUpdateRequestUser.getEmail() != null && !dtoUpdateRequestUser.getEmail().equals(user.getEmail())){

            if(userRepository.existsByEmail(dtoUpdateRequestUser.getEmail())){
                throw new BaseException(new ErrorMessage(MessageType.EMAIL_ALREADY_EXISTS,null));
            }

            user.setEmail(dtoUpdateRequestUser.getEmail());
        }

        if(dtoUpdateRequestUser.getFirstName() != null){
            user.setFirstName(dtoUpdateRequestUser.getFirstName());
        }

        if (dtoUpdateRequestUser.getLastName() != null){
            user.setLastName(dtoUpdateRequestUser.getLastName());
        }

        if (dtoUpdateRequestUser.getUserName() != null){
            user.setUserName(dtoUpdateRequestUser.getUserName());
        }

        if (dtoUpdateRequestUser.getPhone() != null){
            user.setPhone(dtoUpdateRequestUser.getPhone());
        }

        User userDb = userRepository.save(user);

        DtoResponseUser dtoResponseUser = new DtoResponseUser();

        dtoResponseUser.setFirstName(userDb.getFirstName());
        dtoResponseUser.setLastName(userDb.getLastName());
        dtoResponseUser.setUserName(userDb.getUsername());
        dtoResponseUser.setPhone(userDb.getPhone());
        dtoResponseUser.setId(userDb.getId());
        dtoResponseUser.setEmail(userDb.getEmail());


        return dtoResponseUser;
    }

    @Override
    public void deleteUser(Long id) {

        userRepository.deleteById(id);
    }

    @Override
    public void updatePassword(String userName, DtoPasswordUser dtoPasswordUser) {

       User userDb =  userRepository.findByUserName(userName)
               .orElseThrow(()-> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,null)));

       if(!passwordEncoder.matches(dtoPasswordUser.getOldPassword(), userDb.getPassword())){

           throw new BaseException(new ErrorMessage(MessageType.INVALID_CREDENTIALS,null));
       }

       userDb.setPassword(passwordEncoder.encode(dtoPasswordUser.getNewPassword()));

       userRepository.save(userDb);

    }

    @Override
    public List<DtoResponseUser>  getAllUser() {

        List<DtoResponseUser> dtoResponseUserList = new ArrayList<>();

       List<User> userList =  userRepository.findAll();

       if(userList != null) {
           for (User user : userList) {

               DtoResponseUser dtoResponseUser = new DtoResponseUser();

               dtoResponseUser.setFirstName(user.getFirstName());
               dtoResponseUser.setLastName(user.getLastName());
               dtoResponseUser.setUserName(user.getUsername());
               dtoResponseUser.setId(user.getId());
               dtoResponseUser.setPhone(user.getPhone());
               dtoResponseUser.setEmail(user.getEmail());

               dtoResponseUserList.add(dtoResponseUser);

           }
       }

        return dtoResponseUserList;
    }

    @Override
    public void deleteAdminUserById(Long id) {

        userRepository.deleteById(id);


    }
}
