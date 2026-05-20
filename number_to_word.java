import java.util.HashMap;
import java.util.Scanner;


public class number_to_word {

    public static void main(String[] args){
        
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a number with atmost four digits(int)");
        int num = sc.nextInt();
        HashMap<Integer,String> nw=new HashMap<>();

        nw.put(0,"zero");
        nw.put(1,"one");
        nw.put(2,"two");
        nw.put(3,"three");
        nw.put(4,"four");
        nw.put(5,"five");
        nw.put(6,"six");
        nw.put(7,"seven");
        nw.put(8,"eight");
        nw.put(9,"nine");
        nw.put(10,"ten");
        nw.put(11,"eleven");
        nw.put(12,"twelve");
        nw.put(13,"thirteen");
        nw.put(14,"fourteen");
        nw.put(15,"fifteen");
        nw.put(16,"sixteen");
        nw.put(17,"seventeen");
        nw.put(18,"eighteen");
        nw.put(19,"nineteen");

        HashMap<Integer,String> digit=new HashMap<>();
        digit.put(0,"");
        digit.put(1,"");
        digit.put(2,"twenty");
        digit.put(3,"thirty");
        digit.put(4,"forty");
        digit.put(5,"fifty");
        digit.put(6,"sixty");
        digit.put(7,"seventy");
        digit.put(8,"eighty");
        digit.put(9,"ninty");

        String res ="";
        if (num>=1000) {
            res += nw.get(num/1000)+" Thousand ";
            num=num%1000;
        }
        if (num>=100) {
            res +=nw.get(num/100)+" hundred ";
            num =num%100;
        }
        if (num>=20) {
            res += digit.get(num/10)+" ";
            num = num%10;
        }
        if ((num<=10) && (num>=0)){
            res+= nw.get(num);
        }

        System.out.println(res);
        // String num = sc.nextLine();
        // int n=num.length();
        // int[] nums=new int[n];
        
        // for (int i = 0; i < n; i++) {
        //     nums[i]=num.charAt(i)-'0';
            
        // }
        // System.out.println(Arrays.toString(nums));
        // for (int i = 0; i < nums.length; i++) {
        //     System.out.print(nw.get(nums[i])+" ");          
        // }
        // System.out.println();
        


    }
}
