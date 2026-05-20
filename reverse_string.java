


public class reverse_string{
    public static void main(String[] args)
    {
        int[] arr={1,2,3,4,5,6,7,8,9};
        int[] revarr=new int[50];
        int n=arr.length;
        // brute force method
        
        for(int i=0;i<n;i++)
        {
            revarr[i]= arr[n-i-1];
        }
        for (int i=0;i<n;i++)
            System.out.println(revarr[i]);
    }
}