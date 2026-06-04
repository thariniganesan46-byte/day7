public class q9 {
    static int upperCount(String str) {
        int count = 0;

        for (char ch : str.toCharArray()) {
            if (Character.isUpperCase(ch))
                count++;
        }

        return count;
    }

    static int lowerCount(String str) {
        int count = 0;

        for (char ch : str.toCharArray()) {
            if (Character.isLowerCase(ch))
                count++;
        }

        return count;
    }

    public static void main(String[] args) {
        String str = "Java Programming";

        System.out.println("Uppercase = " + upperCount(str));
        System.out.println("Lowercase = " + lowerCount(str));
    }
}