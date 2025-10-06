package com.banking.banking_app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banking.banking_app.model.Account;
import com.banking.banking_app.model.User;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
	
	
	Optional<Account> findByOwner(User owner);
    Optional<Account> findByAccountNumber(String accountNumber);
	

	// Cari semua account berdasarkan username owner
	List<Account> findByOwnerUsername(String username);

	
}
