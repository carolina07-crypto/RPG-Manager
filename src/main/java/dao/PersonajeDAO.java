package com.rpg.dao;

import com.rpg.modelo.Personaje;
import com.rpg.util.ConexionDB;

import java.sql.*;
import java.util.ArrayList;

public class PersonajeDAO {

    public ArrayList<Personaje> listarTodos() {
        ArrayList<Personaje> lista = new ArrayList<>();
        String sql = "SELECT * FROM personajes";
        try (Connection con = ConexionDB.getConexion();
             Statement  st  = con.createStatement();
             ResultSet  rs  = st.executeQuery(sql)) {
            while (rs.next()) {
                Personaje p = new Personaje(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("clase"),
                    rs.getDouble("vida_maxima"),
                    rs.getInt("ataque"),
                    rs.getInt("defensa")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public boolean insertar(Personaje p) {
        String sql = "INSERT INTO personajes (nombre, clase, nivel, vida, vida_maxima, ataque, defensa) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getClase());
            ps.setInt   (3, p.getNivel());
            ps.setDouble(4, p.getVida());
            ps.setDouble(5, p.getVidaMaxima());
            ps.setInt   (6, p.getAtaque());
            ps.setInt   (7, p.getDefensa());
            ps.executeUpdate();
            System.out.println("✅ Personaje guardado en BD.");
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM personajes WHERE id = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Personaje eliminado.");
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizarVida(int id, double nuevaVida) {
        String sql = "UPDATE personajes SET vida = ? WHERE id = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, nuevaVida);
            ps.setInt   (2, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar vida: " + e.getMessage());
            return false;
        }
    }
}