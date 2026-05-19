/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logistik.controller;

import logistik.database.DatabaseConnection;
import logistik.model.Sopir;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SopirController {

    public List<Sopir> getAll() {
        List<Sopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Sopir(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public List<Sopir> search(String keyword) {
        List<Sopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Sopir(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean add(Sopir s) {
        String sql = "INSERT INTO sopir (nama, no_sim, no_hp) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getNama());
            ps.setString(2, s.getNoSim());
            ps.setString(3, s.getNoHp());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public boolean update(Sopir s) {
        String sql = "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getNama());
            ps.setString(2, s.getNoSim());
            ps.setString(3, s.getNoHp());
            ps.setInt(4, s.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM sopir WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
}