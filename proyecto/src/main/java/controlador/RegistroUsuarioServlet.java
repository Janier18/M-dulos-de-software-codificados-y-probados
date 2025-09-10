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
import java.io.IOException;
import modelo.Usuario;
import modelo.UsuarioDAO;

@WebServlet("/RegistroUsuario")
public class RegistroUsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        // Aseguramos que los parámetros lleguen en UTF-8
        request.setCharacterEncoding("UTF-8");

        // Leer parámetros del formulario
        String nombre = request.getParameter("nombre");
        String apellidos = request.getParameter("apellidos");
        String email = request.getParameter("email");
        String contrasena = request.getParameter("contrasena");

        // Validación simple (puedes ampliarla)
        if (nombre == null || nombre.isBlank() ||
            apellidos == null || apellidos.isBlank() ||
            email == null || email.isBlank() ||
            contrasena == null || contrasena.isBlank()) {

            request.setAttribute("error", "Todos los campos son obligatorios.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        // Crear objeto Usuario y llamar al DAO
        Usuario u = new Usuario(nombre, apellidos, email, contrasena);
        UsuarioDAO dao = new UsuarioDAO();

        boolean registrado = dao.registrar(u);

        if (registrado) {
            // Redirigimos a página de éxito
            response.sendRedirect("exito.jsp");
        } else {
            // En caso de fallo, mostramos error y un mensaje (el DAO ya imprime el detalle en consola)
            request.setAttribute("error", "No se pudo registrar el usuario. Tal vez el email ya existe.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Si alguien accede con GET, lo mandamos al formulario
        response.sendRedirect("registro.jsp");
    }
}
