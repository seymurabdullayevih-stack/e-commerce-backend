package e_commerce.first.dto.cartItemsDto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class DtoCartResponse {

    private List<DtoCartItemsResponse> items;// DtoCartItemsResponse

    private BigDecimal totalPrice; // ← bütün məhsulların cəmi

    private Integer totalItems;
}
