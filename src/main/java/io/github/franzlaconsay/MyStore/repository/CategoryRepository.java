package io.github.franzlaconsay.MyStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.github.franzlaconsay.MyStore.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
