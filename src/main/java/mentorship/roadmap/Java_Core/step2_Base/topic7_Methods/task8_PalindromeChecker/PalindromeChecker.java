package mentorship.roadmap.Java_Core.step2_Base.topic7_Methods.task8_PalindromeChecker;

public class PalindromeChecker {

    private static boolean isPalindrome(String text) { //два указателя
        int left = 0; int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) return false;
            left++; right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("abba"));
    }
}
