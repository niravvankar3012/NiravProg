package StringsAssignment;

public class SwapStrings {
    public static void main(String[] args) {
        // Input strings (same size)
        String str1 = "hello";
        String str2 = "world";

        System.out.println("Before Swap: str1 = " + str1 + ", str2 = " + str2);

        // Swap using concatenation and substring
        str1 = str1 + str2; // "helloworld"
        str2 = str1.substring(0, str1.length() - str2.length()); // "hello"
        str1 = str1.substring(str2.length()); // "world"

        System.out.println("After Swap: str1 = " + str1 + ", str2 = " + str2);
    }
}
