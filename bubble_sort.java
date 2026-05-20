import java.util.Arrays;
import java.util.Collections;
public class bubble_sort{
    public int[] bssort(int[] arr)
    {
        int n= arr.length;
        for (int i = 0; i < n-1; i++) {
            int didswap = 0;
            for (int j = 0; j < n-1-i ; j++) {
                if (arr[j]>arr[j+1])
                {
                    int t =arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]=t;
                    didswap =1;
                }
            }
            if (didswap==0){
                break;
            }

        }
        return arr;
    }
    public static void main(String[] args)
    {
        int[] arr ={1,3,2,6,5};
        bubble_sort bs= new bubble_sort();
        int[] res = bs.bssort(arr);

        System.out.print(Arrays.toString(res));
    }
}