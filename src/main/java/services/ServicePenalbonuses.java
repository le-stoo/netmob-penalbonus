package services;

import entities.penalbonuses;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicePenalbonuses implements IService<penalbonuses> {

    @Override
    public void ajouter(penalbonuses p) throws SQLException {
        String sql = "INSERT INTO penalbonuses (id, employee_id, type, penalBonusDescription, finalDecision) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setInt(1, p.getId());
            pst.setString(2, p.getEmployee_id());
            pst.setString(3, p.getType());
            pst.setString(4, p.getPenalBonusDescription());
            pst.setString(5, p.getFinalDecision());
            pst.executeUpdate();
            System.out.println("Penal/Bonus ajouté avec succès!");
        }
    }

    @Override
    public void modifier(penalbonuses p) throws SQLException {
        String sql = "UPDATE penalbonuses SET employee_id=?, type=?, penalBonusDescription=?, finalDecision=? WHERE id=?";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setString(1, p.getEmployee_id());
            pst.setString(2, p.getType());
            pst.setString(3, p.getPenalBonusDescription());
            pst.setString(4, p.getFinalDecision());
            pst.setInt(5, p.getId());
            pst.executeUpdate();
            System.out.println("Penal/Bonus modifié avec succès!");
        }
    }

    @Override
    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM penalbonuses WHERE id=?";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Penal/Bonus supprimé avec succès!");
        }
    }

    @Override
    public List<penalbonuses> afficher() throws SQLException {
        List<penalbonuses> list = new ArrayList<>();
        String sql = "SELECT * FROM penalbonuses";
        try (Statement st = MyDataBase.getInstance().getMyConnection().createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                penalbonuses p = new penalbonuses(
                    rs.getInt("id"),
                    rs.getString("employee_id"),
                    rs.getString("type"),
                    rs.getString("penalBonusDescription"),
                    rs.getString("finalDecision")
                );
                list.add(p);
            }
        }
        return list;
    }

    public List<penalbonuses> afficherByEmployeeId(String employeeId) throws SQLException {
        List<penalbonuses> list = new ArrayList<>();
        String sql = "SELECT * FROM penalbonuses WHERE employee_id = ?";
        try (PreparedStatement pst = MyDataBase.getInstance().getMyConnection().prepareStatement(sql)) {
            pst.setString(1, employeeId);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                penalbonuses p = new penalbonuses(
                    rs.getInt("id"),
                    rs.getString("employee_id"),
                    rs.getString("type"),
                    rs.getString("penalBonusDescription"),
                    rs.getString("finalDecision")
                );
                list.add(p);
            }
        }
        return list;
    }
}
