package array;
import java.util.Arrays;
public class ReverseArrray {
public static void main(String[] args) {
	int[] arr= {8,5,9,9,8,9,3,9,6,7};
	int[] reversed=Arrays.copyOf(arr, arr.length);
	for(int i=0;i<reversed.length/2;i++)
	{
		int temp=reversed[i];
		reversed[i]=reversed[reversed.length-1-i];
		reversed[reversed.length-1-i]=temp;
	}
	System.out.println(Arrays.toString(reversed));
}
}
