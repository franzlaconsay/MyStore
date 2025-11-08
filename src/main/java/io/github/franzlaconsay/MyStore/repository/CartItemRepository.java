package io.github.franzlaconsay.MyStore.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.github.franzlaconsay.MyStore.model.CartItem;
import io.github.franzlaconsay.MyStore.model.Cart;
import io.github.franzlaconsay.MyStore.model.Product;


@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

	Optional<CartItem> findByCartAndProduct(Cart cart, Product product);
}
