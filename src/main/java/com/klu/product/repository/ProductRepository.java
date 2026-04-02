package com.klu.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;

import com.klu.product.model.Product;

public interface ProductRepository

        extends JpaRepository<Product,Integer>{

 // derived query method
 List<Product> findByCategory(String category);

 // price range filter
 List<Product> findByPriceBetween(

         double min,

         double max);

 // JPQL sorting
 @Query("from Product order by price")

 List<Product> getSortedProducts();

 // JPQL expensive products
 @Query("from Product where price > ?1")

 List<Product> getExpensiveProducts(

         double price);

 // JPQL category search
 @Query("from Product where category=?1")

 List<Product> getByCategory(String category);
}