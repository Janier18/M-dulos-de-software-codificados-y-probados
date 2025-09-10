/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.CompraDAO;
import modelo.Compra;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/CompraServlet")
public class CompraServlet extends HttpServlet {

    private final CompraDAO compraDAO = new CompraDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "agregar":
                request.getRequestDispatcher("compraForm.jsp").forward(request, response);
                break;
            case "listar":
            default:
                listarCompras(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");
        if ("insertar".equals(accion)) {
            insertarCompra(request, response);
        } else {
            response.sendRedirect("CompraServlet?accion=listar");
        }
    }

    private void listarCompras(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Compra> compras = compraDAO.listar();
        request.setAttribute("compras", compras);
        request.getRequestDispatcher("compras.jsp").forward(request, response);
    }

    private void insertarCompra(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int codigoProducto = Integer.parseInt(request.getParameter("codigo_producto"));
            int cantidad       = Integer.parseInt(request.getParameter("cantidad"));
            BigDecimal precio  = new BigDecimal(request.getParameter("precio"));
            BigDecimal total   = new BigDecimal(request.getParameter("total"));
            // Si quieres calcularlo en el servidor:
            // BigDecimal total = precio.multiply(BigDecimal.valueOf(cantidad));

            Compra c = new Compra();
            c.setCodigoProducto(codigoProducto);
            c.setCantidad(cantidad);
            c.setPrecio(precio);
            c.setTotal(total);

            compraDAO.insertar(c);
            response.sendRedirect("CompraServlet?accion=listar");
        } catch (Exception e) {
            request.setAttribute("error", "No se pudo guardar la compra: " + e.getMessage());
            request.getRequestDispatcher("compraForm.jsp").forward(request, response);
        }
    }
}
