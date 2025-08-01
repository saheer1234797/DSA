

public class even_odd {
    public static void main(String[] args) {
       // Count *even and odd numbers* in an array.
        int a[]={1,2,3,4,5,6,7,8,9,10,11};
        int evne=0;
        int odd=0;
     
        for( int i=0;i<a.length;i++){
            if(a[i]%2==0){
                evne++;
            }else{
                odd++;
            }
            
        }
        System.out.println("even total count =="+evne);
            System.out.println("odd  total count =="+odd);
    }
    
}
