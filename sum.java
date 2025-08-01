public class sum {
    public static void main(String[]args){
        //Calculate the *average of elements* in an array.
        int a[]={12,3,5,45,67};
      int l=a.length;
        int sum=0;
        for(int i=0;i<a.length;i++){
            sum=sum+a[i];
        }
    int avg=sum/l;
    System.out.println(avg);
    }
    
}
