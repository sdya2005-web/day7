package day7;

public class longestword {
	public static void main(String args[])
	{
		String sc=new String("Longest string in word");
		String[] word=sc.split(" ");
		String longest="";
		for(String num:word)
		{
			if(num.length()>longest.length())
			{
				longest=num;
			}
		}
		System.out.println(longest);
	}

}


