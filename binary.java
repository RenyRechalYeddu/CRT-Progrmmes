package array;
import java.util.Arrays;
public class BinarySearch {
public static void main(String[] args) {
	int[] arr= {10,20,30,40,50};
	Arrays.sort(arr);
	int index=Arrays.binarySearch(arr,50);
	System.out.println("Found at index:"+index);
}
}
