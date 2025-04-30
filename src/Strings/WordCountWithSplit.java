package Strings;

public class WordCountWithSplit {
    public static void main(String[] args) {
        // Input string
        String sentence = "Hello World! Java is awesome.";

        // Split the string by spaces or whitespace
        String[] words = sentence.trim().split("\\s+");

        // Count the words
        int wordCount = words.length;

        System.out.println("The number of words: " + wordCount);
    }
}
