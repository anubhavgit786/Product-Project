package com.anubhav.jpatuts.repositories;

import com.anubhav.jpatuts.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long>
{
    List<Product> findByTitle(String title);

    List<Product> findByTitle(String title, Pageable pageable);

    List<Product> findByTitleOrderByPrice(String title);

    List<Product> findAllByOrderByPriceAsc();

    List<Product> findAllByOrderByPriceDesc();

    List<Product> findAllBy(Sort sort);

    Page<Product> findAll(Pageable pageable);

    List<Product> findByCreatedAtAfterOrderByTitle(LocalDateTime after);

    List<Product> findByQuantityGreaterThanOrPriceLessThan(int quantity, BigDecimal price);

    List<Product> findByTitleLike(String title);

    List<Product> findByTitleContaining(String title);

    List<Product> findByTitleContainingIgnoreCase(String title);

    List<Product> findByTitleContainingIgnoreCase(String title,  Pageable pageable);

//    Optional<ProductEntity> findByTitleAndPrice(String title, BigDecimal price);
    @Query("select e.title, e.price from Product e where e.title=:title and e.price=:price")
    Optional<Product> findByTitleAndPrice(String title, BigDecimal price);


}
