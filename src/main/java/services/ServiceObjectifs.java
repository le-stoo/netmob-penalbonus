package services;

import entities.objectifs;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceObjectifs implements IService<objectifs> {

    @Override
    public void ajouter(objectifs o) throws SQLException {
        String sql = "INSERT INTO objectifs (id, listeTaches, objectifDescription, priority, dateDebut, deadline) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setInt(1, o.getId());
            pst.setString(2, o.getListeTaches());
            pst.setString(3, o.getObjectifDescription());
            pst.setString(4, o.getPriority());
            pst.setDate(5, java.sql.Date.valueOf(o.getDateDebut()));
            pst.setDate(6, java.sql.Date.valueOf(o.getDeadline()));
            pst.executeUpdate();
            System.out.println("Objectif ajouté avec succès!");
        }
    }

    @Override
    public void modifier(objectifs o) throws SQLException {
        String sql = "UPDATE objectifs SET listeTaches=?, objectifDescription=?, priority=?, dateDebut=?, deadline=? WHERE id=?";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setString(1, o.getListeTaches());
            pst.setString(2, o.getObjectifDescription());
            pst.setString(3, o.getPriority());
            pst.setDate(4, java.sql.Date.valueOf(o.getDateDebut()));
            pst.setDate(5, java.sql.Date.valueOf(o.getDeadline()));
            pst.setInt(6, o.getId());
            pst.executeUpdate();
            System.out.println("Objectif modifié avec succès!");
        }
    }

    @Override
    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM objectifs WHERE id=?";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Objectif supprimé avec succès!");
        }
    }

    @Override
    public List<objectifs> afficher() throws SQLException {
        List<objectifs> list = new ArrayList<>();
        String sql = "SELECT * FROM objectifs";
        try (Statement st = MyDataBase.getInstance().getMyConnection().createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                objectifs o = new objectifs(
                    rs.getInt("id"),
                    rs.getString("listeTaches"),
                    rs.getString("objectifDescription"),
                    rs.getString("priority"),
                    rs.getDate("dateDebut").toLocalDate(),
                    rs.getDate("deadline").toLocalDate()
                );
                list.add(o);
            }
        }
        return list;
    }
}
