package array;
import java.util.Scanner;
public class Puzzle {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter two numbers(a & b):");
	System.out.print("a=");
	int a=sc.nextInt();
	System.out.print("b=");
	int b=sc.nextInt();
	int result=a*b+3;
	System.out.println("Result:"+result);
}
}
