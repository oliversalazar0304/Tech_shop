package com.tienda.service;

import com.tienda.domain.Categoria;
import com.tienda.repository.CategoriaRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<Categoria> getCategorias(boolean activo) {
        if (activo) {
            return categoriaRepository.findByActivoTrue();
        }
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Categoria> getCategoria(Integer idCategoria) {
        return categoriaRepository.findById(idCategoria);
    }

    @Transactional
    public void save(Categoria categoria, MultipartFile imagenFile) {
        categoriaRepository.save(categoria);
    }

    @Transactional
    public void delete(Integer idCategoria) {
        if (!categoriaRepository.existsById(idCategoria)) {
            throw new IllegalArgumentException("La categoría con ID " + idCategoria + " no existe.");
        }

        try {
            categoriaRepository.deleteById(idCategoria);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar la categoría. Tiene datos asociados.", e);
        }
    }

    // Método derivado con filtro adicional en Java
    @Transactional(readOnly = true)
    public List<Categoria> consultaCategoriaDerivada(Long cantidadMinProductos, String textoDescripcion) {
        return categoriaRepository
                .findDistinctByActivoTrueAndDescripcionContainingIgnoreCaseAndProductos_ActivoTrue(textoDescripcion)
                .stream()
                .filter(c -> c.getProductos() != null &&
                        c.getProductos().stream().filter(p -> p.isActivo()).count() >= cantidadMinProductos)
                .sorted(Comparator.comparingLong(
                        (Categoria c) -> c.getProductos().stream().filter(p -> p.isActivo()).count()
                ).reversed())
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<Categoria> consultaCategoriaJPQL(Long cantidadMinProductos, String textoDescripcion) {
        return categoriaRepository.consultaCategoriaJPQL(cantidadMinProductos, textoDescripcion);
    }

    @Transactional(readOnly = true)
    public List<Categoria> consultaCategoriaSQL(Long cantidadMinProductos, String textoDescripcion) {
        return categoriaRepository.consultaCategoriaSQL(cantidadMinProductos, textoDescripcion);
    }
}