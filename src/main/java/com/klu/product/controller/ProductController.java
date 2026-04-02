package com.klu.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import com.klu.product.model.Product;

import com.klu.product.repository.ProductRepository;

@RestController

@RequestMapping("/products")

public class ProductController {

 @Autowired

 ProductRepository repo;

 // insert product
 @PostMapping

 public Product addProduct(

         @RequestBody Product p){

  return repo.save(p);
 }

 // search by category
 @GetMapping("/category/{category}")

 public List<Product> byCategory(

         @PathVariable String category){

  return repo.findByCategory(category);
 }

 // price filter
 @GetMapping("/filter")

 public List<Product> filterPrice(

         @RequestParam double min,

         @RequestParam double max){

  return repo.findByPriceBetween(min,max);
 }

 // sort by price
 @GetMapping("/sorted")

 public List<Product> sorted(){

  return repo.getSortedProducts();
 }

 // expensive products
 @GetMapping("/expensive/{price}")

 public List<Product> expensive(

         @PathVariable double price){

  return repo.getExpensiveProducts(price);
 }
}