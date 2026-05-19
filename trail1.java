
public class trail1 {
    public static void main(String[] args)
    {
        int[] a = {1,2,3,4};
        int[] b = {3,4,5};
        int[] l =new int[a.length + b.length];
        int k=0;
        for(int i=0;i<a.length;i++)
        {
            l[k++] =a[i];
        }
        for(int i=0 ;i<b.length;i++){
            l[k++]=b[i];
        }
        int[] result = new int[l.length];
        int r=0;
        for (int i=0;i<k;i++)
        {
            boolean isDuplicate=false;
            for(int j=0;j<r;j++)
            {
                if(l[i]==result[i])
                {
                    isDuplicate = true;
                    break;
                }
                if(!isDuplicate)
                {
                    result[r++]=l[i];
                }
                
            }
            for(i=0;i<result.length;i++)
            {
                System.out.print(result[i]);
                if(i<r-1)System.out.print(",");
            }
        }

    }
    
}
