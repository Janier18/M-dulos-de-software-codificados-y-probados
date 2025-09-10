/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Usuario;
import modelo.UsuarioDAO;

import java.io.IOException;
import java.util.List;

@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "listar":
                List<Usuario> lista = usuarioDAO.listar();
                request.setAttribute("usuarios", lista);
                request.getRequestDispatcher("usuarios.jsp").forward(request, response);
                break;

            case "nuevo":
                // enviar a formulario vacío
                request.getRequestDispatcher("usuarioForm.jsp").forward(request, response);
                break;

            case "editar":
                try {
                    int id = Integer.parseInt(request.getParameter("id"));
                    Usuario u = usuarioDAO.obtenerPorId(id);
                    if (u != null) {
                        request.setAttribute("usuario", u);
                        request.getRequestDispatcher("usuarioForm.jsp").forward(request, response);
                    } else {
                        response.sendRedirect("UsuarioServlet?accion=listar");
                    }
                } catch (NumberFormatException e) {
                    response.sendRedirect("UsuarioServlet?accion=listar");
                }
                break;

            case "eliminar":
                try {
                    int idDel = Integer.parseInt(request.getParameter("id"));
                    usuarioDAO.eliminar(idDel);
                } catch (NumberFormatException e) {
                    // ignorar
                }
                response.sendRedirect("UsuarioServlet?accion=listar");
                break;

            default:
                response.sendRedirect("UsuarioServlet?accion=listar");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        if ("agregar".equals(accion)) {
            Usuario u = new Usuario();
            u.setNombre(request.getParameter("nombre"));
            u.setApellidos(request.getParameter("apellidos"));
            u.setEmail(request.getParameter("email"));
            u.setContrasena(request.getParameter("contrasena"));
            usuarioDAO.registrar(u);
            response.sendRedirect("UsuarioServlet?accion=listar");
            return;
        }

        if ("actualizar".equals(accion)) {
            try {
                Usuario u = new Usuario();
                u.setId_usuario(Integer.parseInt(request.getParameter("id_usuario")));
                u.setNombre(request.getParameter("nombre"));
                u.setApellidos(request.getParameter("apellidos"));
                u.setEmail(request.getParameter("email"));
                u.setContrasena(request.getParameter("contrasena"));
                usuarioDAO.editar(u);
            } catch (NumberFormatException e) {
                // ignorar
            }
            response.sendRedirect("UsuarioServlet?accion=listar");
        }
    }
}
