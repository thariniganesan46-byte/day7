public class q1 {
    static String cleanName(String name) {
        return name.trim();
    }

    public static void main(String[] args) {
        String name = "   Tharini   ";
        System.out.println(cleanName(name));
    }
}