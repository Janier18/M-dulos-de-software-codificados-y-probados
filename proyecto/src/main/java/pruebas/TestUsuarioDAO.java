/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

import modelo.Usuario;
import modelo.UsuarioDAO;

public class TestUsuarioDAO {
    public static void main(String[] args) {
        Usuario u = new Usuario("Prueba", "DAO", "prueba.dao@example.com", "miPassPrueba123");
        UsuarioDAO dao = new UsuarioDAO();
        boolean ok = dao.registrar(u);
        if (ok) {
            System.out.println("✔ Usuario registrado correctamente");
        } else {
            System.out.println("✖ Falló el registro (revisa la consola para detalles)");
        }
    }
}
