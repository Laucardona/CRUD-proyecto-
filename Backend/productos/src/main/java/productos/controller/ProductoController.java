    package productos.controller;
    
    import productos.model.Producto;
    import productos.service.ProductoService;
    
    import org.springframework.http.ResponseEntity;
    
    import org.springframework.web.bind.annotation.*;
    
    import java.util.List;
    
    @CrossOrigin(origins = "http://localhost:4200")
    @RestController
    @RequestMapping("/productos")
    public class ProductoController {
    
        private final ProductoService service;
    
        public ProductoController(
                ProductoService service) {
    
            this.service = service;
        }
    
        @GetMapping
        public List<Producto> getAllProductos() {
    
            return service.getAllProductos();
        }
    
        @GetMapping("/{id}")
        public ResponseEntity<Producto>
        getProductoById(
                @PathVariable Long id) {
    
            Producto producto =
                    service.getProductoById(id);
    
            if (producto == null) {
    
                return ResponseEntity
                        .notFound()
                        .build();
            }
    
            return ResponseEntity.ok(producto);
        }
    
        @PostMapping
        public Producto createProducto(
                @RequestBody Producto producto) {
    
            return service.saveProducto(producto);
        }
    
        @PutMapping("/{id}")
        public ResponseEntity<Producto>
        updateProducto(
                @PathVariable Long id,
                @RequestBody Producto producto) {
    
            Producto actualizado =
                    service.updateProducto(
                            id,
                            producto);
    
            if (actualizado == null) {
    
                return ResponseEntity
                        .notFound()
                        .build();
            }
    
            return ResponseEntity.ok(
                    actualizado);
        }
    
        @DeleteMapping("/{id}")
        public ResponseEntity<Void>
        deleteProducto(
                @PathVariable Long id) {
    
            service.deleteProducto(id);
    
            return ResponseEntity
                    .noContent()
                    .build();
        }
    }