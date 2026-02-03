import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class canso {
    private String titol;
    private String artista;
    private String durada;
    private String genere;
    private String data_pub;

    //CONTRUCTOR
    public canso(String titol, String artista, String durada, String genere, String data_pub) {
        this.titol = titol;
        this.artista = artista;
        this.durada = durada;
        this.genere = genere;
        this.data_pub = data_pub;
    }

    //GETTER
    public String getTitol() {
        return titol;
    }

    public String getArtista() {
        return artista;
    }

    public String getDurada() {
        return durada;
    }

    public String getGenere() {
        return genere;
    }

    public String getData_pub() {
        return data_pub;
    }

    //SETTERS nomes a la durada por canviar si es fa versio extendida o el genere su es reclasifica
    public void setDurada(String durada) {
        this.durada = durada;
    }
    public void setGenere(String genere) {
        this.genere = genere;
    }
    //retorn per pantalla

    @Override
    public String toString() {
        return "canso{" +
                "titol='" + titol + '\'' +
                ", artista='" + artista + '\'' +
                ", durada='" + durada + '\'' +
                ", genere='" + genere + '\'' +
                ", data_pub='" + data_pub + '\'' +
                '}';
    }
}
