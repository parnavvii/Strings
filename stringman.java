import java.util.*;
public class StringManipulation{
	public static void main (String []args){
		String str1 = "Parnavi"; //literal
		String str2 = new String("Gopika"); //new
		char[] str = {'D', 'i', 'y', 'a'};
		String str3 = new String(str);
		
		
		System.out.println("Checking if st1 = st2: ");
		System.out.println(str1==str2);
		
		System.out.println("Checking if st1 = st3: ");
		System.out.println(str1==str3);
		
		System.out.println("Checking if st2 = st3: ");
		System.out.println(str2==str3);
		
		str1.equals(str2);
		
		System.out.println("\"Code is poetry - Unknown\"");
		
	}
}