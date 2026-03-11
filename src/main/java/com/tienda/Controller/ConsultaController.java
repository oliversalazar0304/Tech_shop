package com.tienda.Controller;

import com.tienda.service.CategoriaService;
import com.tienda.service.ProductoService;
import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public ConsultaController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("productos", productoService.getProductos(false));
        model.addAttribute("categoriasConsulta", categoriaService.getCategorias(false));

        model.addAttribute("precioMin", 0);
        model.addAttribute("precioMax", 0);
        model.addAttribute("existenciasMin", 0);
        model.addAttribute("descripcionCategoria", "");

        model.addAttribute("cantidadMinProductos", 0);
        model.addAttribute("textoDescripcion", "");

        return "/consultas/listado";
    }

    @PostMapping("/producto/derivada")
    public String productoDerivada(@RequestParam BigDecimal precioMin,
                                   @RequestParam BigDecimal precioMax,
                                   @RequestParam Integer existenciasMin,
                                   @RequestParam String descripcionCategoria,
                                   Model model) {
        model.addAttribute("productos",
                productoService.consultaProductoDerivada(precioMin, precioMax, existenciasMin, descripcionCategoria));
        model.addAttribute("categoriasConsulta", categoriaService.getCategorias(false));
        return "/consultas/listado";
    }

    @PostMapping("/producto/jpql")
    public String productoJPQL(@RequestParam BigDecimal precioMin,
                               @RequestParam BigDecimal precioMax,
                               @RequestParam Integer existenciasMin,
                               @RequestParam String descripcionCategoria,
                               Model model) {
        model.addAttribute("productos",
                productoService.consultaProductoJPQL(precioMin, precioMax, existenciasMin, descripcionCategoria));
        model.addAttribute("categoriasConsulta", categoriaService.getCategorias(false));
        return "/consultas/listado";
    }

    @PostMapping("/producto/sql")
    public String productoSQL(@RequestParam BigDecimal precioMin,
                              @RequestParam BigDecimal precioMax,
                              @RequestParam Integer existenciasMin,
                              @RequestParam String descripcionCategoria,
                              Model model) {
        model.addAttribute("productos",
                productoService.consultaProductoSQL(precioMin, precioMax, existenciasMin, descripcionCategoria));
        model.addAttribute("categoriasConsulta", categoriaService.getCategorias(false));
        return "/consultas/listado";
    }

    @PostMapping("/categoria/derivada")
    public String categoriaDerivada(@RequestParam Long cantidadMinProductos,
                                    @RequestParam String textoDescripcion,
                                    Model model) {
        model.addAttribute("productos", productoService.getProductos(false));
        model.addAttribute("categoriasConsulta",
                categoriaService.consultaCategoriaDerivada(cantidadMinProductos, textoDescripcion));
        return "/consultas/listado";
    }

    @PostMapping("/categoria/jpql")
    public String categoriaJPQL(@RequestParam Long cantidadMinProductos,
                                @RequestParam String textoDescripcion,
                                Model model) {
        model.addAttribute("productos", productoService.getProductos(false));
        model.addAttribute("categoriasConsulta",
                categoriaService.consultaCategoriaJPQL(cantidadMinProductos, textoDescripcion));
        return "/consultas/listado";
    }

    @PostMapping("/categoria/sql")
    public String categoriaSQL(@RequestParam Long cantidadMinProductos,
                               @RequestParam String textoDescripcion,
                               Model model) {
        model.addAttribute("productos", productoService.getProductos(false));
        model.addAttribute("categoriasConsulta",
                categoriaService.consultaCategoriaSQL(cantidadMinProductos, textoDescripcion));
        return "/consultas/listado";
    }
}