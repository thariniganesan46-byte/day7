public class q6 {
    static String fileName(String file) {
        return file.substring(0, file.lastIndexOf('.'));
    }

    public static void main(String[] args) {
        String file = "report.pdf";
        System.out.println(fileName(file));
    }
}