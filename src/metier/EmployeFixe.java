package metier;

import exception.InvalidWorkDataException;

import java.time.LocalDate;

public class EmployeFixe extends Employe {

    private double salaireBase;
    private double primePerformance;

    public EmployeFixe(int id, String nom, String email, String departement,
                       LocalDate dateEmbauche, double salaireBase, double primePerformance)
            throws InvalidWorkDataException {

        super(id, nom, email, departement, dateEmbauche);

        if (salaireBase < 3000) {
            throw new InvalidWorkDataException("salaire trop bas");
        }

        this.salaireBase = salaireBase;
        this.primePerformance = primePerformance;
    }

    @Override
    public double calculerSalaireBrut() {
        return salaireBase + primePerformance;
    }

    public double getSalaireBase() {
        return salaireBase;
    }

    public double getPrimePerformance() {
        return primePerformance;
    }
}
