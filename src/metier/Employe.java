package metier;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Employe implements IPaye {

    protected int id;
    protected String nom;
    protected String mail;
    protected String departement;
    protected LocalDate dateEmbauche;

    public Employe(int id, String nom, String mail, String departement, LocalDate dateEmbauche) {
        this.id = id;
        this.nom = nom;
        this.mail = mail;
        this.departement = departement;
        this.dateEmbauche = dateEmbauche;
    }

    public int getAnciennete() {
        return (int) ChronoUnit.YEARS.between(dateEmbauche, LocalDate.now());
    }

    public double calculerPrimeAnciennete() {
        int a = getAnciennete();
        double brut = calculerSalaireBrut();

        if (a < 2) {
            return 0;
        } else if (a <= 5) {
            return brut * 0.05;
        } else {
            return brut * 0.10;
        }
    }

    public double calculerNetAPayer() {
        double brut = calculerSalaireBrut();
        double prime = calculerPrimeAnciennete();
        double charges = calculerCharges();

        return brut + prime - charges;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return mail;
    }

    public String getDepartement() {
        return departement;
    }

    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }

    @Override
    public String toString() {
        return nom + " - " + departement + " - salaire net : " + calculerNetAPayer();
    }
}
