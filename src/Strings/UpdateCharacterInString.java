package Strings;

public class UpdateCharacterInString {
    public static void main(String[] args) {
        // Input string
        String original = "hello";
        // Character to be replaced
        char oldChar = 'l';
        // New character
        char newChar = 'x';

        // Convert the string to a character array
        char[] charArray = original.toCharArray();

        // Replace occurrences of the old character
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == oldChar) {
                charArray[i] = newChar;
            }
        }

        // Convert the character array back to a string
        String updatedString = new String(charArray);

        // Print the result
        System.out.println("Original String: " + original);
        System.out.println("Updated String: " + updatedString);
    }
}

