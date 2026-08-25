package e_commerce.first.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoRegisterResponse {

    private String userName;

    private String accessToken;

    private String refresh;
}
