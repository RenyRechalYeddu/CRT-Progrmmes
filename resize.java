package array;
import java.util.Arrays;
public class Resize {
	public static void main(String[] args) {
		int[] oldArr= {1,2,3,4,5,6,7,8,9,0};
		int[] newArr=Arrays.copyOf(oldArr, 17);
		System.out.println(Arrays.toString(newArr));
	}

}
