package com.application.maker.maker.persistence.Dao;

import com.application.maker.maker.persistence.entity.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IProductDAO {

    // DEFINICION METODOS
    List<Product> findAll();

    Optional<Product> findById(Long id);

    List<Product> findPriceByRange(BigDecimal minPrice, BigDecimal maxPrice);

    void save(Product product);

    void deleteById(Long id);

}
