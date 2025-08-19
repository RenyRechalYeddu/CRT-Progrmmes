package array;
import java.util.Arrays;
public class FrequencyCount {
public static void main(String[] args) {
	int[] arr= {1,1,1,1,2,2,3,3,3,4,4,4,4,6,6,6,};
	Arrays.sort(arr);
	int count=1;
	for(int i=1;i<=arr.length;i++)
	{
		if(i<arr.length && arr[i]==arr[i-1]) {
			count++;
		}
		else
		{
			System.out.println(arr[i-1]+"occurs"+count+"times");
		}
	}
}
}
