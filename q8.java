public class q8 {
    static String removeHyphen(String code) {
        return code.replace("-", "");
    }

    public static void main(String[] args) {
        String code = "AB-123-XY";
        System.out.println(removeHyphen(code));
    }
}