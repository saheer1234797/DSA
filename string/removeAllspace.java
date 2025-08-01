
public class removeAllspace {
    public static void main(String[] args) {
        //Remove *all spaces* from a string.And count word also 
        String name="infobeans foundation ho gaya";
        String add=" ";
        int word=1;
        String ab=name.trim();
      for(int i=0;i<=name.length()-1;i++){
        if(name.charAt(i)==' '){
          word++;
        }else{
              add=add+name.charAt(i);
        }
      }
      System.out.println(add);
      System.out.println(" total word "+word);
    }
    
}
