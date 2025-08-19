package array;
import java.util.Arrays;
public class MergeArrays {
public static void main(String[] args) {
	int[]arr1= {10,20,30};
	int[] arr2= {10,40,50};
	int[] merged=Arrays.copyOf(arr1, arr1.length+arr2.length);
	for(int i=0;i<arr2.length;i++)
	{
		merged[arr1.length+i]=arr2[i];
	}
	System.out.println(Arrays.toString(merged));
}
}
