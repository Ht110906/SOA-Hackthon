package com.example.corsdemo;
import com.omnistock.product.service.ProductService;

import com.omnistock.product.model.Product;
import com.omnistock.product.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setProductId(1L);
        product.setName("Laptop");
        product.setCategory("Electronics");
        product.setPrice(new BigDecimal("50000"));
    }

    @Test
    void testAddProduct() {
        when(repository.save(product)).thenReturn(product);

        Product result = service.addProduct(product);

        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        verify(repository).save(product);
    }

    @Test
    void testGetAllProducts() {
        when(repository.findAll()).thenReturn(Arrays.asList(product));

        List<Product> result = service.getAllProducts();

        assertEquals(1, result.size());
        verify(repository).findAll();
    }

    @Test
    void testGetProduct() {
        when(repository.findById(1L)).thenReturn(Optional.of(product));

        Product result = service.getProduct(1L);

        assertEquals("Laptop", result.getName());
        verify(repository).findById(1L);
    }

    @Test
    void testGetProductNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.getProduct(99L));
    }

    @Test
    void testUpdateProduct() {
        Product updated = new Product();
        updated.setName("Mobile");
        updated.setCategory("Electronics");
        updated.setPrice(new BigDecimal("20000"));

        when(repository.findById(1L)).thenReturn(Optional.of(product));
        when(repository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Product result = service.updateProduct(1L, updated);

        assertEquals("Mobile", result.getName());
        assertEquals("Electronics", result.getCategory());
        assertEquals(new BigDecimal("20000"), result.getPrice());
    }

    @Test
    void testDeleteProduct() {
        when(repository.findById(1L)).thenReturn(Optional.of(product));

        service.deleteProduct(1L);

        verify(repository).delete(product);
    }
}
