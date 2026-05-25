package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.model.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}