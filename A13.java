import java.util.ArrayList;

import javax.print.DocFlavor.STRING;

public class A13 {
	

	public static void main(String[] args) {
		int i=0;
		int j=0;
		ArrayList<String> al=new ArrayList<>();
		
		al.add("Red");
		al.add("Green");
		al.add("Black");
		al.add("White");
		al.add("Pink");
		System.out.println(al);
		
		ArrayList<String> al2=new ArrayList<>();
		al2.add("Red");
		al2.add("Green");
		al2.add("Black");
		al2.add("Pink");
		System.out.println(al2);
		
		ArrayList<String> yn=new ArrayList<>();
		
		for (String ad:al)
		{
			if(al2.contains(ad))
			{
				yn.add("Yes");
			}
			else
			{
				yn.add("No");
			}
		}
		
		System.out.println(yn);
		
		

	}

}
