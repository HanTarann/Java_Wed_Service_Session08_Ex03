package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.annotation.RequireManagerApproval;
import ra.edu.annotation.RequireOtp;
import ra.edu.model.dto.request.PaymentRequest;
import ra.edu.model.dto.request.RefundRequest;
import ra.edu.model.entity.Transaction;
import ra.edu.repository.TransactionRepository;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final TransactionRepository transactionRepository;

    public Transaction processDomesticPayment(PaymentRequest request) {
        Transaction transaction = Transaction.builder()
                .transactionCode("DOM001")
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("DOMESTIC")
                .build();

        return transactionRepository.save(transaction);
    }

    @RequireOtp
    public Transaction processInternationalPayment(PaymentRequest request) {

        Transaction transaction = Transaction.builder()
                .transactionCode("INT001")
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("INTERNATIONAL")
                .build();

        return transactionRepository.save(transaction);
    }

    @RequireManagerApproval
    public Transaction processRefund(
            RefundRequest request
    ) {

        Transaction transaction = Transaction.builder()
                .transactionCode(
                        request.getTransactionCode()
                )
                .amount(request.getAmount())
                .currency("REFUND")
                .type("REFUND")
                .build();

        return transactionRepository.save(transaction);
    }
}