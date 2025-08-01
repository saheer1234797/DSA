

public class frequency {
    public static void main(String[] args) {
        // Find the *frequency of each element* in an array.
        int a[]={12,3,4,5,76,89,12,3,4,5,89,89,89};
    //   
    int visit=-1;
    int max=0;
    int maxfreuency=a[0];
        for( int i=0;i<a.length;i++){      
        if(a[i]==visit){
              continue; 
        }      
          int freuncy=1;
            for( int j=i+1;j<a.length;j++){

                if(a[i]==a[j]){
                     
                    freuncy++;
                    a[j]=visit;
                  
                }
            }
            if(freuncy>max){
                max=freuncy;
                maxfreuency=a[i];
            }
        }
             System.out.println(maxfreuency+"  ==  "+max);
    }
}
    

