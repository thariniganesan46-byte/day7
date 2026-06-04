public class q10{
    static boolean isPalindrome(String word) {
        String rev = new StringBuilder(word).reverse().toString();
        return word.equals(rev);
    }

    public static void main(String[] args) {
        String word = "madam";

        if (isPalindrome(word))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}