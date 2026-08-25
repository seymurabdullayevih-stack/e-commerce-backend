package e_commerce.first.dto.userdto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoPasswordUser {

    private String oldPassword;

    private String newPassword;
}
