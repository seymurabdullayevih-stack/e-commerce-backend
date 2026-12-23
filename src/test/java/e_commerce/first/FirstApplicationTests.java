package e_commerce.first;

import e_commerce.first.dto.userdto.DtoResponseUser;
import e_commerce.first.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = {FirstApplication.class})
class FirstApplicationTests {


    @Autowired
    private UserServiceImpl userService;


    @Test
    public void test1GetInfobyUser(){

       DtoResponseUser responseUser = userService.getUserInfoById("ferid_hebibli");


        System.out.println("UserName" + responseUser.getUserName());

    }


}
