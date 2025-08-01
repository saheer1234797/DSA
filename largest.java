public class largest {
    
    public static void main(String[] args) {
       // Find the *largest element* in an array.
       //Calculate the *sum of all elements* in an array.
       int a[]={12,3,5,6,86,2};
       int max=0;
       int min=a[0];
       for(int i=0;i<a.length;i++){
        if(a[i]>max){
            max=a[i];

        }
        if(min>a[i]){
            min=a[i];
        }

       
       }
        System.out.println("Maximum number "+max);
        System.out.println("Maximum number "+min);
    }
}
