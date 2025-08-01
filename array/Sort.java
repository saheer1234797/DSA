

public class Sort {
    public static void main(String[] args){
        // 5. Find the *second largest element* in an array.
// 6. Find the *second smallest element* in an array.
int a[]={12,334,657,78,989};
//989,657,334,78,12

for(int i=0;i<a.length;i++){

    for(int j=0;j<a.length-1;j++){
            
        if(a[j]<a[j+1]){
                                //                              12<334 
             int temp=a[j];             //                         334<657
            a[j]=a[j+1];   //                         989
            a[j+1]=temp;  //                        //0->334   0->657
        }
    }

   
}
for(int arr:a){
    System.out.println(arr);
}


    }
    
}
