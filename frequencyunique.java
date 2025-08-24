import java.util.Scanner;

public class FrequencyUnique {
    public static int getLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (Exception e) {
        }
        return count;
    }

    public static char[] uniqueCharacters(String text) {
        int n = getLength(text);
        char[] temp = new char[n];
        int uniqueCount = 0;
        for (int i = 0; i < n; i++) {
            char c = text.charAt(i);
            boolean isUnique = true;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == c) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                temp[uniqueCount] = c;
                uniqueCount++;
            }
        }
        char[] result = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    public static String[][] getFrequencies(String text) {
        int[] freq = new int[256];
        int n = getLength(text);
        for (int i = 0; i < n; i++) {
            freq[text.charAt(i)]++;
        }
        char[] uniques = uniqueCharacters(text);
        String[][] result = new String[uniques.length][2];
        for (int i = 0; i < uniques.length; i++) {
            result[i][0] = String.valueOf(uniques[i]);
            result[i][1] = String.valueOf(freq[uniques[i]]);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String[][] frequencies = getFrequencies(text);
        System.out.printf("%-10s %-10s%n", "Char", "Frequency");
        for (int i = 0; i < frequencies.length; i++) {
            System.out.printf("%-10s %-10s%n", frequencies[i][0], frequencies[i][1]);
        }
    }
}
