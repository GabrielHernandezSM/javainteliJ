import java.text.NumberFormat;
import java.util.Locale;


public class article {
    private String codi; //string 4 caracters
    private String descripcio; //string
    private int unitats; //no pot ser negatiu
    private float preu; //Float no pot ser inferior a 10 cents
    private int iva;

    public article(String _codi, String _descripcio, int _unitats, float _preu, int _iva) {
        //verificar dades
        if (_codi.length() != 4) throw new Error("El codi ha e tenir 4 caràcters");
        if (_unitats < 0) throw new Error("Les unitats no poden ser negatives");
        if (_preu < 0.1) throw new Error("El preu no pot ser inferior a 10 cèntims");
        if (_iva != 0 && _iva != 4 && _iva != 5 && _iva != 10 && _iva != 21) throw new Error("El tant per cent d'IVA només pot ser 0, 4, 5, 10 o 21");


        //Inicializador de atributos
        codi = _codi;
        descripcio = _descripcio;
        unitats = _unitats;
        preu = _preu;
        iva = _iva;
    }

    //GETTERS
    public String getCodi() {return codi;}
    public String getDescripcio() {return descripcio;}
    public int getUnitats() {return unitats;}
    public float getPreu() {return preu;}
    public int getIva() {return iva;}

    //SETTERS
    public boolean setUnitat(int _unitats){
        if(_unitats < 0)
            return false;
        unitats = _unitats;
        return true;
    }
    public boolean setPreu(float _preu) {
        if (_preu < 0.1) {
            return false;
        }
        preu = _preu;
        return true;
    }
    public boolean setIva(int _iva) {
        if (_iva != 0 && _iva != 4 && iva != 5 && _iva != 10 && _iva != 21)
            return false;
        iva = _iva;
        return true;
    }
    //CALCULAR PREU FINAL
    public float getPreuFinal() {
        float total = unitats * preu;
        return total + total * iva/100;
    }

    @Override
    public String toString() {
        return codi + " : " + descripcio + " : " + String.format("%.2f €", getPreuFinal());
    }
}
