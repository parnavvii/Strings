
import java.util.Scanner;

public class CharFrequency {
    public static String[][] getFrequencies(String text) {
        int[] freq = new int[256];
        for (int i = 0; i < text.length(); i++) {
            freq[text.charAt(i)]++;
        }
        int count = 0;
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) count++;
        }
        String[][] result = new String[count][2];
        int idx = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (freq[c] > 0) {
                result[idx][0] = String.valueOf(c);
                result[idx][1] = String.valueOf(freq[c]);
                freq[c] = 0;
                idx++;
            }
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
