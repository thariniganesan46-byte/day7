public class q3 {
    static int countChars(String str) {
        return str.replace(" ", "").length();
    }

    public static void main(String[] args) {
        String str = "Hello World";
        System.out.println(countChars(str));
    }
}