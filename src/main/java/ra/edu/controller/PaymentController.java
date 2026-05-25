package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.PaymentRequest;
import ra.edu.model.dto.request.RefundRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Transaction;
import ra.edu.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<ApiDataResponse<Transaction>>
    domesticPayment(
            @Valid
            @RequestBody
            PaymentRequest request
    ) {

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thanh toán nội địa thành công",
                        paymentService
                                .processDomesticPayment(
                                        request
                                ),
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping("/international")
    public ResponseEntity<ApiDataResponse<Transaction>>
    internationalPayment(
            @Valid
            @RequestBody
            PaymentRequest request
    ) {

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thanh toán quốc tế thành công",
                        paymentService
                                .processInternationalPayment(
                                        request
                                ),
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping("/refund")
    public ResponseEntity<ApiDataResponse<Transaction>>
    refund(
            @Valid
            @RequestBody
            RefundRequest request
    ) {

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Refund thành công",
                        paymentService
                                .processRefund(request),
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }
}