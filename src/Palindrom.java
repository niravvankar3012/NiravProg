public class Palindrom {
    public static void main(String[] args) {
        /*Write a program that checks if a given string is a palindrome, considering
        case sensitivity, and ignoring
        spaces and special characters.*/
        String str = " m#am@am";
        System.out.println(isPalindrome(str));
    }

    public static boolean isPalindrome(String str) {
//        str = str.trim();
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(c);
            }
        }
        String cleanString = sb.toString();

        int left = 0;
        int right = cleanString.length() - 1;
        while (left <= right) {
            if (cleanString.charAt(left) != cleanString.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
