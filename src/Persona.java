import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Persona {
    private String nif; //8 digits lletra
    private String nom;
    private String dataNaixement;  /*formato DD-MM-AAAA*/

    /*Constructor*/
    public Persona(String nif, String nom, String dataNaixement) {
        this.nif = nif;
        this.nom = nom;
        this.dataNaixement = dataNaixement;
    }
    //calcular edat
    public int getEdat() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate data = LocalDate.parse(dataNaixement, formatter);
        LocalDate now = LocalDate.now();

        return Period.between(data, now).getYears();
    }

    @Override
    public String toString() {
        return "Persona{ " +
                nif + " | "
                + nom + " | " +
                 getEdat() + " anys | " +
                '}';
    }
}


