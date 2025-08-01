

public class reverse {
    public static void main(String[] args) {
       // 1. Reverse a string without using library functions.

    String name="saheer";
    String rev= "";
   for(int  i=name.length()-1;i>=0;i--){
    rev=rev + name.charAt(i);
    
   }
      System.out.println(rev);


    }
    
}
