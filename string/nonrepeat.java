
public class nonrepeat {
    public static void main(String[] args) {
      //Find the *first non-repeating character* in a string.
int nonrepetchar;
char n=' ';
    String name="ctyBus";
    for(int i=0;i<=name.length()-1;i++){
        nonrepetchar=0;
        for(int j=0;j<name.length();j++){
            if(i!=j&&name.charAt(i)==name.charAt(j)){
              nonrepetchar++;
            }
        }
         if(nonrepetchar==0){
           n=name.charAt(i);
           break;
        }
      
    }
    if(n!=' '){
 System.out.println(n+"");
    }else{
        System.out.println("not availabel ");
    }
   
    }
    
}
