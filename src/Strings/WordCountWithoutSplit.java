package Strings;

public class WordCountWithoutSplit {
    public static void main(String[] args) {
        // Input string
        String sentence = "Hello World! Java is awesome.";

        // Initialize word count
        int wordCount = 0;
        boolean isWord = false;
        int endOfLine = sentence.length() - 1;
        
        
        // Iterate through the string
        for (int i = 0; i < sentence.length(); i++) {
            // Check if the current character is a letter
            if (Character.isLetterOrDigit(sentence.charAt(i)) && i != endOfLine) {
                isWord = true;
            } else if (!Character.isLetterOrDigit(sentence.charAt(i)) && isWord) {
                wordCount++;
                isWord = false; // Reset the flag
            } else if (Character.isLetterOrDigit(sentence.charAt(i)) && i == endOfLine) {
                wordCount++;
            }
        }

        System.out.println("The number of words: " + wordCount);
    }
}

