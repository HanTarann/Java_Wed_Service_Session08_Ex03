package ra.edu.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class RefundRequest {
    @NotBlank(message = "Transaction code không được để trống")
    @Pattern(
            regexp = "^TXN[0-9]+$",
            message = "Transaction code không hợp lệ"
    )
    private String transactionCode;

    @Positive(message = "Amount phải > 0")
    private Double amount;
}