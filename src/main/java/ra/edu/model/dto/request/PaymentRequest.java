package ra.edu.model.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PaymentRequest {
    @NotNull(message = "Amount không được null")
    @Positive(message = "Amount phải > 0")
    private Double amount;

    @NotNull(message = "Currency không được null")
    private String currency;
}