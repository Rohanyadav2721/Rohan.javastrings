public class StringMethodsDemo {
    public static void main(String[] args) {

        // Creating strings
        String str1 = "Hello";
        String str2 = "World";

        // 1. length()
        System.out.println("Length of str1: " + str1.length());

        // 2. concat()
        String str3 = str1.concat(" " + str2);
        System.out.println("Concatenated string: " + str3);

        // 3. toUpperCase() and toLowerCase()
        System.out.println("Uppercase: " + str3.toUpperCase());
        System.out.println("Lowercase: " + str3.toLowerCase());

        // 4. substring()
        System.out.println("Substring (0 to 5): " + str3.substring(0, 5));

        // 5. equals()
        String str4 = "hello";
        System.out.println("str1 equals str4: " + str1.equals(str4));

        // 6. replace()
        String replaced = str3.replace("World", "Java");
        System.out.println("After replace: " + replaced);

        // 7. charAt()
        System.out.println("Character at index 1: " + str1.charAt(1));
    }
}