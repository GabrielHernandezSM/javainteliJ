public class testArticle {
    public static void main(String[] args) {

        article a1 = new article("A001", "Llapis", 11, 0.50f, 21);
        article a2 = new article("A002", "Bolígraf", 5, 1.20f, 21);
        article a3 = new article("A003", "Quadern", 3, 2.75f, 10);
        article a4 = new article("A004", "Goma", 20, 0.30f, 4);
        article a5 = new article("A005", "Bolígraf", 2, 1.20f, 21);


        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
        System.out.println(a5);
    }
}
