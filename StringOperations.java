public class StringOperations {
    public static void main(String[] args) {
        String str1 = "Parth Shivaji Panaskar,";      // Replace with your full name
        String str2 = "Govt. College of Engg. ,Karad";        // Replace with your college name

        // Concatenation
        String concatenated = str1 + " - " + str2;

        // Length
        int lengthStr1 = str1.length();
        int lengthStr2 = str2.length();

        // Comparison
        boolean equals = str1.equals(str2);
        boolean equalsIgnoreCase = str1.equalsIgnoreCase(str2);

        // Substring
        String substrStr1 = str1.length() >= 5 ? str1.substring(0, 5) : str1;
        String substrStr2 = str2.length() >= 5 ? str2.substring(0, 5) : str2;

        // Case conversion
        String upperStr1 = str1.toUpperCase();
        String lowerStr1 = str1.toLowerCase();

        // Replace spaces with underscores
        String replacedStr1 = str1.replace(' ', '_');
        String replacedStr2 = str2.replace(' ', '_');

        // Display results
        System.out.println("Concatenated String: " + concatenated);
        System.out.println("Length of str1: " + lengthStr1);
        System.out.println("Length of str2: " + lengthStr2);
        System.out.println("str1 equals str2: " + equals);
        System.out.println("str1 equalsIgnoreCase str2: " + equalsIgnoreCase);
        System.out.println("Substring of str1: " + substrStr1);
        System.out.println("Substring of str2: " + substrStr2);
        System.out.println("str1 to Uppercase: " + upperStr1);
        System.out.println("str1 to Lowercase: " + lowerStr1);
        System.out.println("str1 after replacing spaces: " + replacedStr1);
        System.out.println("str2 after replacing spaces: " + replacedStr2);
    }
}
