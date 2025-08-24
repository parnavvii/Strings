import java.util.Scanner;
public class StringMethods{
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		String name = s.nextLine();
		String lang = s.nextLine();
		String exp = s.nextLine();
		
		String[] fullname = name.split(" ");
        for (String word : fullname) {
            System.out.println(word);
		}
		
		int length = exp.length();
		System.out.println(length);
		
		String lang2 = lang.toUpperCase();
		System.out.println(lang2);
		
		s.close();
	}
}