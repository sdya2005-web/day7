package day7;

import java.util.Arrays;
import java.util.Scanner;

public class anagramcheck {
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
	String name= sc.nextLine();
	String name2=sc.nextLine();
	String s=name.toLowerCase();
	String sd=name2.toLowerCase();
	if(s.length()!=sd.length())
	{
		System.out.println("false");
		
	}
	char[] arr=s.toCharArray();
	char[] arr2=sd.toCharArray();
	Arrays.sort(arr);
	Arrays.sort(arr2);
	System.out.println(Arrays.equals(arr,arr2));
	
}
}


