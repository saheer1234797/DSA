
import java.util.Scanner;

public class frechvency {
    public static void main(String[] args) {
       // Find the *frequency of each character* in a string.
        System.out.println("Enter the String");
        Scanner sc=new Scanner(System.in);
        String st=sc.nextLine();
     
        int frechvency;
        for(int i=0;i<=st.length()-1;i++){
            char current=st.charAt(i);
            if(st.indexOf(current)!=i)
            continue;
            int count=0;
            for(int j=0;j<=st.length()-1;j++){
                if(st.charAt(j)==current){
                    count++;
                }
            }
            System.out.println(current+" = "+count);
        
           
    }
    
}
}
