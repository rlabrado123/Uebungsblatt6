package h2;
import java.util.Arrays;
public class H2_main {
public static void main(String[] args) {
	int[] test= {2,7,1,9};
	int[] test1= {2,7,1,9};
	int w=4, x=3;
	int[] result = change(test, test1, w, x);
	System.out.println(Arrays.toString(result));
}
public static int[] change(int[] a, int[] b, int start, int end){
	
	if (end <= start) {
        return new int[0]; 
    }
    if (Arrays.compare(a, b) != 0) {
        return Arrays.copyOfRange(a, 0, a.length);
    }
    int[] kopie = Arrays.copyOfRange(a, 0, a.length); 
    Arrays.sort(kopie);                                
    return Arrays.copyOfRange(kopie, start, end);
}
}
