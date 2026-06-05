package productos.rest;

import productos.dto.ProductoDto;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;

import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

public class ClienteRest {

    private final String URL =
            "http://localhost:8080/productos";

    public void listarProductos() {

        Client cliente = ClientBuilder.newClient();

        try {

            WebTarget target =
                    cliente.target(URL);

            Response response =
                    target.request(
                                    MediaType.APPLICATION_JSON)
                            .get();

            List<ProductoDto> productos =
                    response.readEntity(
                            new GenericType<List<ProductoDto>>() {
                            });

            System.out.println("\nLISTA PRODUCTOS");

            productos.forEach(System.out::println);

        } finally {

            cliente.close();
        }
    }

    public void consultarProducto(Long id) {

        Client cliente = ClientBuilder.newClient();

        try {

            WebTarget target =
                    cliente.target(URL + "/" + id);

            Response response =
                    target.request(
                                    MediaType.APPLICATION_JSON)
                            .get();

            if (response.getStatus() == 200) {

                ProductoDto producto =
                        response.readEntity(
                                ProductoDto.class);

                System.out.println(producto);

            } else {

                System.out.println(
                        "Producto no encontrado");
            }

        } finally {

            cliente.close();
        }
    }

    public void guardarProducto(
            ProductoDto producto) {

        Client cliente = ClientBuilder.newClient();

        try {

            WebTarget target =
                    cliente.target(URL);

            Response response =
                    target.request(
                                    MediaType.APPLICATION_JSON)
                            .post(
                                    Entity.entity(
                                            producto,
                                            MediaType.APPLICATION_JSON
                                    )
                            );

            ProductoDto guardado =
                    response.readEntity(
                            ProductoDto.class);

            System.out.println(
                    "Producto guardado");

            System.out.println(
                    guardado);

        } finally {

            cliente.close();
        }
    }

    public void actualizarProducto(
            Long id,
            ProductoDto producto) {

        Client cliente = ClientBuilder.newClient();

        try {

            WebTarget target =
                    cliente.target(URL + "/" + id);

            Response response =
                    target.request(
                                    MediaType.APPLICATION_JSON)
                            .put(
                                    Entity.entity(
                                            producto,
                                            MediaType.APPLICATION_JSON
                                    )
                            );

            ProductoDto actualizado =
                    response.readEntity(
                            ProductoDto.class);

            System.out.println(
                    "Producto actualizado");

            System.out.println(
                    actualizado);

        } finally {

            cliente.close();
        }
    }

    public void eliminarProducto(Long id) {

        Client cliente = ClientBuilder.newClient();

        try {

            WebTarget target =
                    cliente.target(URL + "/" + id);

            Response response =
                    target.request()
                            .delete();

            if (response.getStatus() == 204) {

                System.out.println(
                        "Producto eliminado");
            }

        } finally {

            cliente.close();
        }
    }
}