package metier;

import exception.InvalidWorkDataException;
import java.time.LocalDate;

public class Employehoraire extends Employe {

    private double tauxHoraire;
    private double heuresTravaillees;

    public Employehoraire(int id, String nom, String email, String departement,
                          LocalDate dateEmbauche, double tauxHoraire, double heuresTravaillees)
            throws InvalidWorkDataException {

        super(id, nom, email, departement, dateEmbauche);

        // si h plus de  240 donc erreur
        if (heuresTravaillees > 240) {
            throw new InvalidWorkDataException("heures depassent 240h,trop");
        }

        this.tauxHoraire = tauxHoraire;
        this.heuresTravaillees = heuresTravaillees;
    }

    // si h > 180 les hs en plus sont payes 25% de plus

    public double calculerSalaireBrut() {

        if (heuresTravaillees <= 180) {
            return tauxHoraire * heuresTravaillees;
        }

        double partNormale = 180 * tauxHoraire;
        double partSupp = (heuresTravaillees - 180) * tauxHoraire * 1.25;

        return partNormale + partSupp;
    }

    public double getTauxHoraire() { return tauxHoraire; }
    public double getHeuresTravaillees() { return heuresTravaillees; }
}
