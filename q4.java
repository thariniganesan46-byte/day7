public class q4 {
    static String cleanNumber(String num) {
        return num.replace(" ", "");
    }

    public static void main(String[] args) {
        String num = "98765 43210";
        System.out.println(cleanNumber(num));
    }
}