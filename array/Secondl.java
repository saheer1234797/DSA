
public class secondl {
    public static void main(String[] args) {
            // 5. Find the *second largest element* in an array.
// 6. Find the *second smallest element* in an array.
        int second=0;
        int a[]={12,32,45,77,99,53};
        int first=0;
        for(int i=0;i<a.length;i++){
         if(a[i]>first){
            second=first;
           first=a[i];
        
         }else{
         if(a[i]!=first&& a[i]>second){
            second=a[i];
         }  
        }
         }
         

        
        System.out.println(first);
        System.out.println(second);
    }
}
    

