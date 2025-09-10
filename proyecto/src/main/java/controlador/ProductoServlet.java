/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ProductoDAO;
import modelo.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {

    private ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar"; // acción por defecto

        switch (accion) {
            case "nuevo":
                request.getRequestDispatcher("productoForm.jsp").forward(request, response);
                break;

            case "editar":
                int idEditar = Integer.parseInt(request.getParameter("id"));
                Producto productoEditar = dao.obtenerPorId(idEditar);
                request.setAttribute("producto", productoEditar);
                request.setAttribute("edit", true);
                request.getRequestDispatcher("productoForm.jsp").forward(request, response);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
                response.sendRedirect("ProductoServlet?accion=listar");
                break;

            case "listar":
            default:
                List<Producto> lista = dao.listar();
                request.setAttribute("listaProductos", lista);
                request.getRequestDispatcher("productos.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("codigo_producto");
        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        double precio = Double.parseDouble(request.getParameter("precio"));

        Producto p = new Producto();
        p.setNombre(nombre);
        p.setCategoria(categoria);
        p.setPrecio(precio);

        if (id == null || id.isEmpty()) {
            // Agregar
            dao.agregar(p);
        } else {
            // Editar
            p.setCodigo_producto(Integer.parseInt(id));
            dao.editar(p);
        }

        response.sendRedirect("ProductoServlet?accion=listar");
    }
}
