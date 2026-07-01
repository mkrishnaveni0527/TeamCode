package module1programs;

import java.util.Scanner;

public class Forloopscanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
for(int i=1;i<=20;i++)
{
System.out.println("student rool no"+i);	
Scanner s1 =new Scanner(System.in);
System.out.println("What is your name?");
String name =s1.next();
System.out.println("What is your age?");
int age=s1.nextInt();
System.out.println(name);
System.out.println(age);
}
	}

}
