package dao;

import exception.InvalidWorkDataException;
import metier.Employe;
import metier.EmployeFixe;
import metier.Employehoraire;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeDAO {

    private final Connection conn;

    public EmployeDAO() throws SQLException {
        conn = DatabaseConnection.getInstance();
    }

    public void save(Employe e) throws SQLException {
        String sql = "INSERT INTO employes (nom, email, departement, date_embauche, type, " +
                "salaire_base, prime_performance, taux_horaire, heures_travaillees) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, e.getNom());
        ps.setString(2, e.getEmail());
        ps.setString(3, e.getDepartement());
        ps.setDate(4, Date.valueOf(e.getDateEmbauche()));

        if (e instanceof EmployeFixe) {
            EmployeFixe ef = (EmployeFixe) e;
            ps.setString(5, "FIXE");
            ps.setDouble(6, ef.getSalaireBase());
            ps.setDouble(7, ef.getPrimePerformance());
            ps.setNull(8, Types.DOUBLE);
            ps.setNull(9, Types.DOUBLE);
        } else {
            Employehoraire eh = (Employehoraire) e;
            ps.setString(5, "HORAIRE");
            ps.setNull(6, Types.DOUBLE);
            ps.setNull(7, Types.DOUBLE);
            ps.setDouble(8, eh.getTauxHoraire());
            ps.setDouble(9, eh.getHeuresTravaillees());
        }

        ps.executeUpdate();
        ps.close();
    }

    public List<Employe> findAll() throws SQLException, InvalidWorkDataException {
        List<Employe> liste = new ArrayList<>();
        String sql = "SELECT * FROM employes";

        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            int id = rs.getInt("id");
            String nom = rs.getString("nom");
            String email = rs.getString("email");
            String dept = rs.getString("departement");
            LocalDate date = rs.getDate("date_embauche").toLocalDate();
            String type = rs.getString("type");

            if ("FIXE".equals(type)) {
                double base = rs.getDouble("salaire_base");
                double prime = rs.getDouble("prime_performance");
                liste.add(new EmployeFixe(id, nom, email, dept, date, base, prime));
            } else {
                double taux = rs.getDouble("taux_horaire");
                double heures = rs.getDouble("heures_travaillees");
                liste.add(new Employehoraire(id, nom, email, dept, date, taux, heures));
            }
        }

        rs.close();
        st.close();
        return liste;
    }

    public Map<String, Double> getMasseSalarialeParDept() throws SQLException, InvalidWorkDataException {
        Map<String, Double> rapport = new HashMap<>();
        List<Employe> tous = findAll();

        for (Employe e : tous) {
            String dept = e.getDepartement();
            double net = e.calculerNetAPayer();
            rapport.put(dept, rapport.getOrDefault(dept, 0.0) + net);
        }

        return rapport;
    }

    public void augmenterSalaireBase(double pourcentage) throws SQLException {
        String sql = "UPDATE employes SET salaire_base = salaire_base * ? WHERE type = 'FIXE'";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDouble(1, 1 + (pourcentage / 100));

        int nb = ps.executeUpdate();
        System.out.println(nb + " employe(s) mis a jour");
        ps.close();
    }
}
