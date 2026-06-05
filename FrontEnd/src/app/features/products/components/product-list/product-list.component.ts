import { Component, OnInit } from '@angular/core';
import {
  ProductService,
  Producto
} from '../../../../core/services/product.service';

@Component({
  selector: 'app-product-list',
  templateUrl: './product-list.component.html',
  styleUrls: ['./product-list.component.scss']
})
export class ProductListComponent implements OnInit {

  products: Producto[] = [];

  constructor(
    private productService: ProductService
  ) {}

  ngOnInit(): void {
    this.loadProducts();
  }

  loadProducts(): void {

    this.productService.getProducts()
      .subscribe({
        next: (data) => {
          this.products = data;
        },
        error: (err) => {
          console.error(err);
        }
      });
  }

  deleteProduct(id: number): void {

    this.productService.deleteProduct(id)
      .subscribe({
        next: () => {
          this.loadProducts();
        },
        error: (err) => {
          console.error(err);
        }
      });
  }

  editarProducto(product: Producto): void {

    this.productService.productoEditando = {
      ...product
    };

  }

}