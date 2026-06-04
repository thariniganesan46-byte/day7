public class q5 {
    static String firstName(String name) {
        return name.split(" ")[0];
    }

    public static void main(String[] args) {
        String name = "Tharini G";
        System.out.println(firstName(name));
    }
}