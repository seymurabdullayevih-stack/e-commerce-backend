package e_commerce.first.dto.order;


import lombok.Data;

@Data
public class DtoAdminStatusOrders {

    private boolean pending;

    private boolean confirmed;

    private boolean shipped;

    private boolean delivered;

    private boolean cancelled;

}
