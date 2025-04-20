package com.king.repo;

import com.king.entity.ProductEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends R2dbcRepository<ProductEntity, Long> {
    // This interface will automatically provide CRUD operations for ProductEntity
    // You can add custom query methods here if needed
}
