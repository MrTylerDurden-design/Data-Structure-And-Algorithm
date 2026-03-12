package DSA;
import java.util.Scanner;
//To find sum of given target
public class TwoSum {

    static int []nums(int[] arr,int out) {
        int []a=new int[2];
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == out)
                {
                    a[0]=i;
                    a[1]=j;
                    break;
                }

            }
        }
        return a;
    }
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 5, 6, 7, 8, 9};
        int output = sc.nextInt();
        int []r=nums(arr,output);
        System.out.println(r[0]+ " "+r[1]);


    }

}
