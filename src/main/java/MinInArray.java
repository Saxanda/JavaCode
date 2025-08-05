import java.util.Arrays;
import java.util.OptionalInt;

public class MinInArray {
public static Integer findMinimum(int[] arr){
    if (arr==null || arr.length==0) {return null;}
    int minValue = arr[0];
    for (int num: arr) {
        if (num < minValue){
            minValue = num;
        }
    }

    return minValue;
}

public static OptionalInt findMinStream(int[] arr) {

    return Arrays.stream(arr).min();
    }
    public static void main(String[] args) {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5,-7};
        System.out.println(findMinimum(arr));
        System.out.println(findMinStream(arr));
    }
}
