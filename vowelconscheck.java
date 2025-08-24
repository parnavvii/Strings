import java.util.Scanner;

public class VowelConsonantCounter {
    public static String checkCharType(char ch) {
        if (ch >= 'A' && ch <= 'Z') ch = (char)(ch + 32);
        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') return "Vowel";
            else return "Consonant";
        }
        return "Not a Letter";
    }

    public static int[] countVowelsConsonants(String str) {
        int vowelCount = 0, consonantCount = 0;
        for (int i = 0;; i++) {
            try {
                char ch = str.charAt(i);
                String type = checkCharType(ch);
                if (type.equals("Vowel")) vowelCount++;
                else if (type.equals("Consonant")) consonantCount++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }
        return new int[] {vowelCount, consonantCount};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        int[] result = countVowelsConsonants(input);
        System.out.println("\nTotal Vowels: " + result[0]);
        System.out.println("Total Consonants: " + result[1]);
    }
}


