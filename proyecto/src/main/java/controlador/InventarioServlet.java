/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.InventarioDAO;
import modelo.Inventario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/InventarioServlet")
public class InventarioServlet extends HttpServlet {

    private InventarioDAO dao = new InventarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo":
                request.getRequestDispatcher("inventarioForm.jsp").forward(request, response);
                break;

            case "editar":
                int idEdit = Integer.parseInt(request.getParameter("id"));
                Inventario invEdit = dao.obtenerPorId(idEdit);
                request.setAttribute("inventario", invEdit);
                request.getRequestDispatcher("inventarioForm.jsp").forward(request, response);
                break;

            case "eliminar":
                int idDel = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idDel);
                response.sendRedirect("InventarioServlet?accion=listar");
                break;

            default: // listar
                List<Inventario> lista = dao.listar();
                request.setAttribute("listaInventario", lista);
                request.getRequestDispatcher("inventario.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = request.getParameter("id_inventario") != null && !request.getParameter("id_inventario").isEmpty()
                ? Integer.parseInt(request.getParameter("id_inventario")) : 0;
        int cantidad = Integer.parseInt(request.getParameter("cantidad_producto"));
        String atributo = request.getParameter("atributo");

        Inventario inv = new Inventario();
        inv.setId_inventario(id);
        inv.setCantidad_producto(cantidad);
        inv.setAtributo(atributo);

        if (id == 0) {
            dao.agregar(inv);
        } else {
            dao.editar(inv);
        }

        response.sendRedirect("InventarioServlet?accion=listar");
    }
}
