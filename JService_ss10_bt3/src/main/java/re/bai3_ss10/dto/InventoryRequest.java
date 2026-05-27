package re.bai3_ss10.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InventoryRequest {

    @NotBlank
    private String sku;

    @NotNull
    @Min(1)
    private Long quantity;

    @NotNull
    private Long keeperId;

    public String getSku() {
        return sku;
    }

    public Long getQuantity() {
        return quantity;
    }

    public Long getKeeperId() {
        return keeperId;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public void setKeeperId(Long keeperId) {
        this.keeperId = keeperId;
    }
}
