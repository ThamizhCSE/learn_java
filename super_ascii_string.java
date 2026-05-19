import java.util.*;

public class super_ascii_string {

    public boolean check_it(String str){
        int[] arr=new int[26];
        for(int i=0;i<str.length();i++)
        {
            char ch =str.charAt(i);
            arr[ch - 'a']++;
        }
        for(int i=0;i<26;i++){
            if(arr[i]>0)
            {
                int expected=i+1;
                if (arr[i]!=expected) {
                    return false;
                }
            }
            
        }
        return true;

    }

    public static void main(String[] args)
    {
        // super ascii string - count of character = respective super ascii code
        super_ascii_string sas = new super_ascii_string();
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        if(sas.check_it(str.toLowerCase())==true)
        {
            System.out.println("it is super ascii string");
        }
        else{
            System.out.print("it is not super ascii string");
        }
    }
    
}
