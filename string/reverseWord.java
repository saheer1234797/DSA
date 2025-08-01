public class reverseWord {
    public static void main(String[]args){
        String word="i love java";
      String [] spilti=word.split(" ");
    String fi=" ";
      for(int i=1;i<=spilti.length;i++){
       String w=spilti[i];
        String nA=" ";
        for(int j=w.length()-1;j>=0;j--){
            nA=nA+w.charAt(j);
               
        }
        fi=fi+nA+" ";



      }
    System.out.print(fi);

    }
    
}
