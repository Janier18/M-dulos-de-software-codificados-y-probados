/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

import modelo.Usuario;

public class TestUsuario {
    public static void main(String[] args) {
        // Crear un usuario de prueba
        Usuario u = new Usuario("Janier", "Suarez", "suarezjanier2004@gmail.com", "miPass123");

        // Imprimir en consola (usa el método toString de Usuario)
        System.out.println(u);

        // Probar getters
        System.out.println("Nombre: " + u.getNombre());
        System.out.println("Apellidos: " + u.getApellidos());
        System.out.println("Email: " + u.getEmail());
        System.out.println("Contraseña: " + u.getContrasena());
    }
}
