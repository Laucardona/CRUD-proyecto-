import { Component, DoCheck } from '@angular/core';
import {
  ProductService,
  Producto
} from '../../../../core/services/product.service';

@Component({
  selector: 'app-product-form',
  templateUrl: './product-form.component.html',
  styleUrls: ['./product-form.component.scss']
})
export class ProductFormComponent implements DoCheck {

  productoEditando: Producto | null = null;

  codigo = '';
  nombre = '';
  descripcion = '';

  precio: number | null = null;
  cantidad: number | null = null;

  estado = 'Activo';

  constructor(
    private productService: ProductService
  ) {}

  ngDoCheck(): void {

    const producto =
      this.productService.productoEditando;

    if (
      producto &&
      this.productoEditando?.id !== producto.id
    ) {

      this.productoEditando = producto;

      this.codigo = producto.codigo;
      this.nombre = producto.nombre;
      this.descripcion = producto.descripcion;
      this.precio = producto.precio;
      this.cantidad = producto.cantidad;
      this.estado = producto.estado;
    }
  }

  guardarProducto(): void {

    const producto: Producto = {
      codigo: this.codigo,
      nombre: this.nombre,
      descripcion: this.descripcion,
      precio: this.precio ?? 0,
      cantidad: this.cantidad ?? 0,
      estado: this.estado
    };

    if (this.productoEditando?.id) {

      this.productService
        .updateProduct(
          this.productoEditando.id,
          producto
        )
        .subscribe({
          next: () => {

            alert('Producto actualizado');

            this.limpiarFormulario();

            window.location.reload();
          },
          error: (err) => {
            console.error(err);
          }
        });

    } else {

      this.productService
        .createProduct(producto)
        .subscribe({
          next: () => {

            alert('Producto guardado');

            this.limpiarFormulario();

            window.location.reload();
          },
          error: (err) => {
            console.error(err);
          }
        });
    }
  }

  limpiarFormulario(): void {

    this.productoEditando = null;

    this.codigo = '';
    this.nombre = '';
    this.descripcion = '';

    this.precio = null;
    this.cantidad = null;

    this.estado = 'Activo';

    this.productService.productoEditando = null;
  }

  get isValid(): boolean {

    return (
      this.codigo.trim() !== '' &&
      this.nombre.trim() !== '' &&
      this.precio !== null &&
      this.precio > 0 &&
      this.cantidad !== null &&
      this.cantidad >= 0
    );
  }
}