package Assignment.Lab1;

import java.util.Scanner;

public class OddNumbers {

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n;
        int num=1;
        System.out.print("Enter the value of n:");
        n=sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.print(num + " ");
            num+=2;

        }

    }
}
