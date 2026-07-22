/** Level 2: checks whether an object's text is a palindrome. */
public class PalindromeDemo {
    public static void main(String[] args) {
        PalindromeChecker checker = new PalindromeChecker("Madam");
        checker.displayResult();
    }
}

class PalindromeChecker {
    private String text;
    public PalindromeChecker(String text) { this.text = text; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public boolean isPalindrome() {
        String normalized = text.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return normalized.contentEquals(new StringBuilder(normalized).reverse());
    }
    public void displayResult() { System.out.println(text + " is palindrome: " + isPalindrome()); }
}
