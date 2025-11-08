package io.github.franzlaconsay.MyStore.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.github.franzlaconsay.MyStore.model.Account;
import io.github.franzlaconsay.MyStore.model.Cart;


@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

	Optional<Cart> findByAccount(Account account);
}
