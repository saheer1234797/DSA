import java.util.Scanner;

public class chanageCase {
    public static void main(String[] args) {
       // Convert *lowercase to uppercase* and vice versa. 
       System.out.println("Enter the char ");
       Scanner sc=new Scanner(System.in);
       String st=sc.nextLine();

       String result=" ";
       for(int i=0;i<=st.length()-1;i++){
            char ch=st.charAt(i);
       if(ch>='a'&&ch<='z'){
        result=result+(char)(ch-32);
       }else{
        if(ch>='A'&&ch<='Z'){
            result=result+(char)(ch+32);
        }else{
            result+=ch;
        }
       }

       }
       System.out.println(result);
    }
    
}
