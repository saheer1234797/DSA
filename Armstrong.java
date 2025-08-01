
import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the start number ");
        int start = sc.nextInt();

        System.out.print("Enter the end number");
        int end = sc.nextInt();

        System.out.println("Armstrong numbers between " + start + " and " + end + " are");

        for (int i = start; i <= end; i++) {
            int number = i;
            int length = 0;
            
            int temp = number;
            while (temp != 0) {
               length=length+1;
               temp=temp/10;
            }

      
            int sum = 0;
            temp = number;
            while (temp != 0) {
                int rem = temp % 10;
                int multi = 1;

             
                for (int j = 1; j <= length; j++) {
                 multi=multi*rem;
                }

           
                sum=sum+multi;
            temp=temp/10;
            }

         
            if (sum == number) {
                System.out.println("Armstrogn number "+number);
            }else{
                System.out.println("Not armstrong number"+number );
            }
        }

      
    }
}
