package io.github.franzlaconsay.MyStore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.github.franzlaconsay.MyStore.model.Account;
import io.github.franzlaconsay.MyStore.model.Orders;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {

	List<Orders> findByAccount(Account account);
}
