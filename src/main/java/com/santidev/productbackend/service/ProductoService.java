package com.santidev.productbackend.service;

import com.santidev.productbackend.entity.Producto;
import com.santidev.productbackend.repository.ProductoRepository;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    /**
     * Encuentra todos los productos
     * @return Lista de todos los productos
     */
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    /**
     * Encuentra un producto por su ID
     * @param id ID del producto a buscar
     * @return Optional con el producto si existe, vacío si no existe
     */
    public Optional<Producto> findById(@NonNull Long id) {
        Objects.requireNonNull(id, "El ID del producto no puede ser null");
        return productoRepository.findById(id);
    }

    /**
     * Guarda un producto (crea uno nuevo o actualiza uno existente)
     * @param producto Producto a guardar
     * @return Producto guardado
     */
    public Producto save(@NonNull Producto producto) {
        Objects.requireNonNull(producto, "El producto no puede ser null");
        return productoRepository.save(producto);
    }

    /**
     * Elimina un producto por su ID
     * @param id ID del producto a eliminar
     */
    public void deleteById(@NonNull Long id) {
        Objects.requireNonNull(id, "El ID del producto no puede ser null");
        productoRepository.deleteById(id);
    }
}

