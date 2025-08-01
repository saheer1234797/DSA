
import java.util.Scanner;



public class palindrom {
    public static void main(String[] args) {
        System.out.println("ENter the String for palindrome ");
       

        Scanner sc=new Scanner(System.in);
       String  str=sc.next();
       String rev="";
       String original=str;

        for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
        }
        if(rev.equals(original)){
            System.out.println("It is Palindrome ");
        }else{
            System.out.println("not palindrome ");
        }
    }
    
}
