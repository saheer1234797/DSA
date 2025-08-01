
import java.util.Scanner;

public class wowels_constant {
    public static void main(String[] args) {
    //Count the number of *vowels and consonants* in a string.

    System.out.println("ENter the String ");
Scanner sc=new Scanner(System.in);
String str=sc.next();
int wowels=0;
int constnt=0;
    for(int i=0;i<=str.length()-1;i++){
        if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'){
            wowels++;
        }else{
            constnt++;
        }
    }
    System.out.println("total wowels ="+wowels);
    System.out.println("total constant = "+constnt);



}
}
    

