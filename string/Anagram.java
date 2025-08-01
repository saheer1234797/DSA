

public class Anagram {
    public static void main(String[] args) {
       // Check if two strings are *anagrams* of each other.

       String first="silent";
       String second="listens";
   int count=0;
       for(int i=0;i<first.length();i++){
        for(int j=0;j<second.length();j++){
          if(first.charAt(i)==second.charAt(j)){  
            count++;
          }
        }
       }
       if(count==first.length()&&count==second.length())
{
    System.out.println("Anagram "+count+"   "+first.length());
}else{
System.out.println("not Anangram");
}
    }
}
