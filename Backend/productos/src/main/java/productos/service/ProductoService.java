package productos.service;

import productos.model.Producto;
import productos.repository.ProductoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(
            ProductoRepository repository) {

        this.repository = repository;
    }

    public List<Producto> getAllProductos() {

        return repository.findAll();
    }

    public Producto getProductoById(Long id) {

        return repository.findById(id)
                .orElse(null);
    }

    public Producto saveProducto(
            Producto producto) {

        if (producto.getNombre() == null ||
                producto.getNombre().isBlank()) {

            throw new RuntimeException(
                    "El nombre es obligatorio");
        }

        if (producto.getPrecio() < 0) {

            throw new RuntimeException(
                    "El precio no puede ser negativo");
        }

        if (producto.getCantidad() < 0) {

            throw new RuntimeException(
                    "La cantidad no puede ser negativa");
        }

        if (repository.existsByCodigo(
                producto.getCodigo())) {

            throw new RuntimeException(
                    "El código ya existe");
        }

        return repository.save(producto);
    }

    public Producto updateProducto(Long id, Producto producto) {

        Producto existente =
                repository.findById(id)
                        .orElse(null);

        if(existente == null){
            return null;
        }

        existente.setCodigo(producto.getCodigo());
        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setCantidad(producto.getCantidad());
        existente.setEstado(producto.getEstado());

        return repository.save(existente);
    }

    public void deleteProducto(Long id) {

        repository.deleteById(id);
    }
}