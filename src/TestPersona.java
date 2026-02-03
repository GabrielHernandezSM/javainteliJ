public class TestPersona {
    public static void main(String[] args) {

        Persona p1 = new Persona("12345678G", "Pere", "11-06-1968");
        Persona p2 = new Persona("26283267S", "Gabriel", "06-09-2007");
        Persona p3 = new Persona("14361648L", "Messi", "30-05-1987");

        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());

    }
}
