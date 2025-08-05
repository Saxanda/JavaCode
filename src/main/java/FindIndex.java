public class FindIndex {
    public static int findIndex(int[] arr, int target){
        for (int i=0; i<arr.length; i++){
            if (arr[i]==target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
    int[] arr = {12,98,4,5,7,8,90,-5,4};
    int target = -10;
    if (findIndex(arr,target) == -1) {
        System.out.println(" Parameter is not existed in the list:" + target);}
    else  {System.out.println(findIndex(arr,target));}
    }
}
