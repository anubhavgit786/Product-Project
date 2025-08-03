package com.anubhav.jpatuts.controllers;

import com.anubhav.jpatuts.models.Product;
import com.anubhav.jpatuts.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/products")
@RequiredArgsConstructor
public class ProductController
{

    private final int PAGE_SIZE = 5;

    private final ProductRepository productRepository;


    /*@GetMapping
    public List<Product> getAllProducts()
    {
        return this.productRepository.findByTitleOrderByPrice("Mazza");
    }*/

    /*@GetMapping
    public List<Product> getAllProducts()
    {
        return this.productRepository.findAllByOrderByPriceAsc();
    }*/

    /*@GetMapping
    public List<Product> getAllProducts()
    {
        return this.productRepository.findAllByOrderByPriceDesc();
    }*/

    /*@GetMapping
    public List<Product> getAllProducts(@RequestParam(defaultValue = "id") String sortBy)
    {
        Sort sort = Sort.by(Sort.Direction.ASC, sortBy);
        return this.productRepository.findAllBy(sort);
    }*/

    /*@GetMapping
    public List<Product> getAllProducts(@RequestParam(defaultValue = "id") String sortBy)
    {
        Sort sort = Sort.by(Sort.Direction.DESC, sortBy);
        return this.productRepository.findAllBy(sort);
    }*/

    /*@GetMapping
    public List<Product> getAllProducts(@RequestParam(defaultValue = "id") String sortBy)
    {
        Sort sort = Sort.by(Sort.Order.asc(sortBy));
        return this.productRepository.findAllBy(sort);
    }*/

    /*@GetMapping
    public List<Product> getAllProducts(@RequestParam(defaultValue = "id") String sortBy)
    {
        Sort sort = Sort.by(Sort.Order.desc(sortBy));
        return this.productRepository.findAllBy(sort);
    }*/

     /*@GetMapping
    public List<Product> getAllProducts()
    {
        Sort sort = Sort.by(Sort.Order.asc("price"), Sort.Order.asc("quantity"));
        return this.productRepository.findAllBy(sort);
    }*/

       /*@GetMapping
    public List<Product> getAllProducts()
    {
        Pageable pageable = PageRequest.of(0, PAGE_SIZE);
        return this.productRepository.findAll(pageable).getContent();
    }*/

    /*@GetMapping
    public List<Product> getAllProducts()
    {
        Sort sort = Sort.by(Sort.Order.asc("price"), Sort.Order.asc("quantity"));
        Pageable pageable = PageRequest.of(0, PAGE_SIZE, sort);
        return this.productRepository.findAll(pageable).getContent();
    }*/

    /*@GetMapping
    public Page<Product> getAllProducts(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "0") Integer pageNumber)
    {
        Sort sort = Sort.by(Sort.Order.asc(sortBy));
        Pageable pageable = PageRequest.of(pageNumber, PAGE_SIZE, sort);
        return this.productRepository.findAll(pageable);
    }*/

    @GetMapping
    public List<Product> getAllProducts(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "0") Integer pageNumber)
    {
        Sort sort = Sort.by(Sort.Order.asc(sortBy));
        Pageable pageable = PageRequest.of(pageNumber, PAGE_SIZE, sort);
        return this.productRepository.findAll(pageable).getContent();
    }





}
