/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.VentaDAO;
import modelo.Venta;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/VentaServlet")
public class VentaServlet extends HttpServlet {

    private final VentaDAO ventaDAO = new VentaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "listar":
                listarVentas(request, response);
                break;
            case "agregar":
                request.getRequestDispatcher("ventaForm.jsp").forward(request, response);
                break;
            default:
                listarVentas(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");
        if ("insertar".equals(accion)) {
            insertarVenta(request, response);
        }
    }

    private void listarVentas(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Venta> lista = ventaDAO.listar();
        request.setAttribute("ventas", lista);
        request.getRequestDispatcher("ventas.jsp").forward(request, response);
    }

    private void insertarVenta(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try {
            int codigoProducto = Integer.parseInt(request.getParameter("codigo_producto"));
            int idUsuario      = Integer.parseInt(request.getParameter("id_usuario"));
            int cantidad       = Integer.parseInt(request.getParameter("cantidad"));
            BigDecimal valorTotal  = new BigDecimal(request.getParameter("valor_total"));

            Venta v = new Venta();
            v.setCodigoProducto(codigoProducto);
            v.setIdUsuario(idUsuario);
            v.setCantidad(cantidad);
            v.setValorTotal(valorTotal);

            boolean ok = ventaDAO.insertar(v);

            if (ok) {
                response.sendRedirect("VentaServlet?accion=listar");
            } else {
                request.setAttribute("error", "Error al insertar la venta.");
                request.getRequestDispatcher("ventaForm.jsp").forward(request, response);
            }

        } catch (Exception e) {
            request.setAttribute("error", "Error al insertar venta: " + e.getMessage());
            request.getRequestDispatcher("ventaForm.jsp").forward(request, response);
        }
    }
}
