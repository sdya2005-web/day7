package day7;

public class countvowelcons {
	public static void main(String args[])
	{
	String name=new String("HEllo");
	String s=name.toLowerCase();
	char[] arr=s.toCharArray();
	int count=0;
	int cos=0;
	
	for(char num:arr)
	{
		if(num=='a'||num=='e'||num=='i'||num=='o'||num=='u') {
			count++;
		}
		else
		{
			cos++;
		}
	}
	System.out.println(count);
	System.out.println(cos);
	
} 
}

