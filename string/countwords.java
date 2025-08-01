

import java.util.Scanner;

public class countwords {
    public static void main(String[] args) {
    //Count the number of *words* in a string.
        System.out.println("Enter the String ");
        Scanner sc=new Scanner(System.in);
        int space=1;
        String name=sc.nextLine();
       for(int i=0;i<=name.length()-1;i++){
          if(name.charAt(i)==' '){
            space++;
          }
       } 
       System.out.println(space);
    }
    
}
