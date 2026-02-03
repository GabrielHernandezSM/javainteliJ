public class Data {
    private int dia;
    private int mes;
    private int any;

//contructor
    public Data(int dia, int mes, int any) {
        setDiaMes(dia, mes, any);
    }
//GETTERS
    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAny() {
        return any;
    }

    //SETTERS
    public void setDiaMes(int dia, int mes, int any) {
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mes invalid ");
        }
        if (dia < 1 || dia > diaMes(mes, any)) {
            throw new IllegalArgumentException("Dia invalid ");
        }
        this.dia = dia;
        this.mes = mes;
        this.any = any;
    }


    public int diaMes(int mes, int any) {
        switch (mes){
            case 4: case 6: case 9:case 11:
                return 30;
            case 2:
                return anyTrasapas(any);
            default:
                return 31;
        }
    }

    @Override
    public String toString() {
        return dia + "-" + mes + "-" + any ;
    }

    public int anyTrasapas(int any) {
        if (any % 400 == 0) {
            return 29;
        }
        else if (any % 4 == 0 && any % 100 != 0){
            return 29;
        }
        else {
            return 28;
        }


    }

}

