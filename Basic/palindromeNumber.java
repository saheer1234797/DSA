
import java.util.Scanner;



public class palindromeNumber {
    
public static void main(String[] args) {
    System.out.println("Enter the number ");
    Scanner sc=new Scanner(System.in);
    int number=sc.nextInt();
    int temp=number;
    int rev=0;//123
    int t1=number;
while(t1!=0){
    int rem=t1%10;
    rev=rev*10+rem;
    t1=t1/10;
}
System.out.println(rev);
if(temp==rev){
    System.out.println("Palindrome number "+temp);
}else{
    System.out.println("Not palindrome ");
}
   
}
}
