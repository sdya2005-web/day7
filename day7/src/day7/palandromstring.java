package day7;

public class palandromstring {
	public static void main(String args[])
	{
	String name=new String("hello");
	int start=0;
	int end=name.length()-1;
	while(start<end)
	{
		if(name.charAt(start)!=name.charAt(end))
		{
			System.out.println("false");
			
	
        } 
		start++;
		end--;		
     }
	System.out.println("true");
    }
}

