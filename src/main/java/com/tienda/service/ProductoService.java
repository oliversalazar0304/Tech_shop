package com.tienda.service;

import com.tienda.domain.Producto;
import com.tienda.repository.ProductoRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Transactional(readOnly = true)
    public List<Producto> getProductos(boolean activo) {
        if (activo) {
            return productoRepository.findByActivoTrue();
        }
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Producto> getProducto(Integer idProducto) {
        return productoRepository.findById(idProducto);
    }

    @Transactional
    public void save(Producto producto, MultipartFile imagenFile) {
        productoRepository.save(producto);
    }

    @Transactional
    public void delete(Integer idProducto) {
        if (!productoRepository.existsById(idProducto)) {
            throw new IllegalArgumentException("El producto con ID " + idProducto + " no existe.");
        }

        try {
            productoRepository.deleteById(idProducto);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar el producto. Tiene datos asociados.", e);
        }
    }

    @Transactional(readOnly = true)
    public List<Producto> consultaProductoDerivada(BigDecimal precioMin, BigDecimal precioMax,
                                                   Integer existenciasMin, String descripcionCategoria) {
        return productoRepository
                .findByActivoTrueAndPrecioBetweenAndExistenciasGreaterThanAndCategoria_ActivoTrueAndCategoria_DescripcionContainingIgnoreCaseOrderByPrecioAsc(
                        precioMin, precioMax, existenciasMin, descripcionCategoria);
    }

    @Transactional(readOnly = true)
    public List<Producto> consultaProductoJPQL(BigDecimal precioMin, BigDecimal precioMax,
                                               Integer existenciasMin, String descripcionCategoria) {
        return productoRepository.consultaProductoJPQL(precioMin, precioMax, existenciasMin, descripcionCategoria);
    }

    @Transactional(readOnly = true)
    public List<Producto> consultaProductoSQL(BigDecimal precioMin, BigDecimal precioMax,
                                              Integer existenciasMin, String descripcionCategoria) {
        return productoRepository.consultaProductoSQL(precioMin, precioMax, existenciasMin, descripcionCategoria);
    }
}