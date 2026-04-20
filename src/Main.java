import dao.EmployeDAO;
import exception.InvalidWorkDataException;
import metier.Employe;
import metier.EmployeFixe;
import metier.Employehoraire;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        EmployeDAO dao;
        try {
            dao = new EmployeDAO();
        } catch (Exception ex) {
            System.out.println("erreur de connexion a la base : " + ex.getMessage());
            return;
        }

        // --- creation des employes ---
        try {
            EmployeFixe e1 = new EmployeFixe(0, "Ali Karimi", "alinakk@gmail.com",
                    "RH", LocalDate.of(2018, 3, 15), 8000, 1500);

            Employehoraire e2 = new Employehoraire(0, "Sara Benali", "saraggahj@gmail.com",
                    "IT", LocalDate.of(2021, 7, 1), 60, 200);

            EmployeFixe e3 = new EmployeFixe(0, "Youssef Alami", "youssefbonoo@gmail.com",
                    "Logistique", LocalDate.of(2015, 1, 10), 7000, 2000);

            dao.save(e1);
            dao.save(e2);
            dao.save(e3);

            System.out.println("employes enregistre!\n");

        } catch (InvalidWorkDataException ex) {
            System.out.println("donnees invalides : " + ex.getMessage());
        } catch (Exception ex) {
            System.out.println("erreur : " + ex.getMessage());
        }

        //  affichage de  tous les employes
        try {
            List<Employe> liste = dao.findAll();
            System.out.println(" ## liste des employes ##");
            for (Employe e : liste) {
                System.out.println(e);
            }

        } catch (Exception ex) {
            System.out.println("erreur : " + ex.getMessage());
        }

        // rapport par chaque departement
        try {
            Map<String, Double> rapport = dao.getMasseSalarialeParDept();
            System.out.println("\n masse salariale par departement");
            for (Map.Entry<String, Double> entry : rapport.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue() + " DH");
            }

        } catch (Exception ex) {
            System.out.println("erreur : " + ex.getMessage());
        }

        // augmenter de  10% fixies
        try {
            dao.augmenterSalaireBase(10);
        } catch (Exception ex) {
            System.out.println("erreur : " + ex.getMessage());
        }
    }
}
