package com.order_management.product_service.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.order_management.product_service.Entitys.Products;
import com.order_management.product_service.repo.productRepository;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private productRepository productRepository;

    @InjectMocks
    private ProductController productController;

    @Test
    void testGetProduct() {

        Products product = new Products();
        product.setID(1L);
        product.setName("Laptop");
        product.setPrice(50000);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        Products result = productController.getProduct(1L);

        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        assertEquals(50000, result.getPrice());

        verify(productRepository).findById(1L);
    }

    @Test
    void testGetProductNotFound() {

        when(productRepository.findById(100L))
                .thenReturn(Optional.empty());

        Products result = productController.getProduct(100L);

        assertNull(result);

        verify(productRepository).findById(100L);
    }

    @Test
    void testSaveProduct() {

        Products product = new Products();
        product.setID(1L);
        product.setName("Laptop");
        product.setPrice(50000);

        when(productRepository.save(any(Products.class)))
                .thenReturn(product);

        Products saved = productController.saveProduct(product);

        assertNotNull(saved);
        assertEquals("Laptop", saved.getName());

        verify(productRepository).save(any(Products.class));
    }

    @Test
    void testDatabaseException() {

        when(productRepository.findById(1L))
                .thenThrow(new RuntimeException("Database Error"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> productController.getProduct(1L));

        assertEquals("Database Error", exception.getMessage());
    }

    @Test
    void testArgumentCaptor() {

        Products product = new Products();
        product.setID(1L);
        product.setName("Laptop");
        product.setPrice(50000);

        when(productRepository.save(any(Products.class)))
                .thenReturn(product);

        productController.saveProduct(product);

        ArgumentCaptor<Products> captor =
                ArgumentCaptor.forClass(Products.class);

        verify(productRepository).save(captor.capture());

        Products captured = captor.getValue();

        assertEquals("Laptop", captured.getName());
        assertEquals(50000, captured.getPrice());
    }
}