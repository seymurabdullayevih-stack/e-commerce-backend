package e_commerce.first.dto.userdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoUpdateRequestUser {


    private String firstName;

    private String lastName;

    private String userName;

    private String email;

    private String phone;
}
