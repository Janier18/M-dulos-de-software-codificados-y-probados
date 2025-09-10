/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import modelo.Compra;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {
    private Connection con;

    public CompraDAO() {
        con = Conexion.getConexion();
    }

    // Insertar una compra
    public void insertar(Compra compra) {
        String sql = "INSERT INTO compras (codigo_producto, cantidad, precio, total) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, compra.getCodigoProducto());
            ps.setInt(2, compra.getCantidad());
            ps.setBigDecimal(3, compra.getPrecio());
            ps.setBigDecimal(4, compra.getTotal());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listar todas las compras
    public List<Compra> listar() {
        List<Compra> lista = new ArrayList<>();
        String sql = "SELECT * FROM compras ORDER BY fecha DESC";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Compra c = new Compra();
                c.setIdCompra(rs.getInt("id_compra"));
                c.setCodigoProducto(rs.getInt("codigo_producto"));
                c.setCantidad(rs.getInt("cantidad"));
                c.setPrecio(rs.getBigDecimal("precio"));
                c.setTotal(rs.getBigDecimal("total"));
                c.setFecha(rs.getTimestamp("fecha"));
                lista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
