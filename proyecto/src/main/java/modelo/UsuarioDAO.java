/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private static final String INSERT_SQL =
        "INSERT INTO usuarios (nombre, apellidos, email, contrasena) VALUES (?, ?, ?, ?)";
    private static final String CHECK_EMAIL_SQL =
        "SELECT id_usuario FROM usuarios WHERE email = ?";

    // Inserta un usuario. Devuelve true si se insertó correctamente.
    public boolean registrar(Usuario u) {
        // Evita duplicar emails (por la UNIQUE en la BD)
        if (u.getEmail() != null && existeEmail(u.getEmail())) {
            System.out.println("Ya existe un usuario con el email: " + u.getEmail());
            return false;
        }

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellidos());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getContrasena()); // en producción: guarda hash, no texto plano

            int filas = ps.executeUpdate();
            return filas == 1;
        } catch (SQLException e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }

    // Comprueba si ya existe un email en la tabla
    public boolean existeEmail(String email) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(CHECK_EMAIL_SQL)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); // si hay fila, existe
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar email: " + e.getMessage());
            return false;
        }
    }

    // ===============================
    // 🔹 Métodos CRUD adicionales
    // ===============================

    // 1. Listar usuarios
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId_usuario(rs.getInt("id_usuario"));
                u.setNombre(rs.getString("nombre"));
                u.setApellidos(rs.getString("apellidos"));
                u.setEmail(rs.getString("email"));
                u.setContrasena(rs.getString("contrasena"));
                lista.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    // 2. Editar usuario
    public boolean editar(Usuario u) {
        String sql = "UPDATE usuarios SET nombre=?, apellidos=?, email=?, contrasena=? WHERE id_usuario=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellidos());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getContrasena());
            ps.setInt(5, u.getId_usuario());

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error al editar usuario: " + e.getMessage());
            return false;
        }
    }

    // 3. Eliminar usuario
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }
    
    // dentro de UsuarioDAO (agrega esto)
    public Usuario obtenerPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        try (Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId_usuario(rs.getInt("id_usuario"));
                u.setNombre(rs.getString("nombre"));
                u.setApellidos(rs.getString("apellidos"));
                u.setEmail(rs.getString("email"));
                u.setContrasena(rs.getString("contrasena"));
                return u;
            }
        }
    } catch (SQLException e) {
        System.out.println("Error al obtener usuario por id: " + e.getMessage());
    }
    return null;
}

}
