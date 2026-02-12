package services;

import entities.demandes;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDemandes implements IService<demandes> {

    @Override
    public void ajouter(demandes d) throws SQLException {
        String sql = "INSERT INTO demandes (employee_id, sujet, body, type, attachments) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setString(1, d.getEmployee_id());
            pst.setString(2, d.getSujet());
            pst.setString(3, d.getBody());
            pst.setString(4, d.getType());
            pst.setString(5, d.getAttachments());
            pst.executeUpdate();
            System.out.println("Demande ajoutée avec succès!");
        }
    }

    @Override
    public void modifier(demandes d) throws SQLException {
        String sql = "UPDATE demandes SET employee_id=?, sujet=?, body=?, type=?, attachments=? WHERE id=?";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setString(1, d.getEmployee_id());
            pst.setString(2, d.getSujet());
            pst.setString(3, d.getBody());
            pst.setString(4, d.getType());
            pst.setString(5, d.getAttachments());
            pst.setInt(6, d.getId());
            pst.executeUpdate();
            System.out.println("Demande modifiée avec succès!");
        }
    }

    @Override
    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM demandes WHERE id=?";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Demande supprimée avec succès!");
        }
    }

    @Override
    public List<demandes> afficher() throws SQLException {
        List<demandes> list = new ArrayList<>();
        String sql = "SELECT * FROM demandes";
        try (Statement st = MyDataBase.getInstance().getMyConnection().createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                demandes d = new demandes(
                    rs.getInt("id"),
                    rs.getString("employee_id"),
                    rs.getString("sujet"),
                    rs.getString("body"),
                    rs.getString("type"),
                    rs.getString("attachments")
                );
                list.add(d);
            }
        }
        return list;
    }

    public List<demandes> afficherByEmployeeId(String employeeId) throws SQLException {
        List<demandes> list = new ArrayList<>();
        String sql = "SELECT * FROM demandes WHERE employee_id = ?";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setString(1, employeeId);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                demandes d = new demandes(
                    rs.getInt("id"),
                    rs.getString("employee_id"),
                    rs.getString("sujet"),
                    rs.getString("body"),
                    rs.getString("type"),
                    rs.getString("attachments")
                );
                list.add(d);
            }
        }
        return list;
    }
}
