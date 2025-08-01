

public class dublicate {
    public static void main(String[] args) {
           //remove *duplicates* from a sorted array.
        int a[]={12,3,456,7,867,89,90};
        
     
     for( int i=0;i<a.length;i++){
        for(int j=i+1;j<a.length;j++){
          
            if(a[i]<a[j]){
          
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            }

        }
    System.out.println(a[i]);

     }
     }
    }
    

