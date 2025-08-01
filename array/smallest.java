

public class smallest {
    public static void main(String[] args) {
        
    
    int a[]={12,32,46,-64,77};

    int firstmin=a[0];
    int secondmin=a[1];
    //    int firstmin = Integer.MAX_VALUE;
    //     int secondmin = Integer.MAX_VALUE;
   
    for(int i=0;i<a.length;i++){
        if(a[i]<firstmin){
               secondmin=firstmin;
            firstmin=a[i];
         
        }else{
            if(a[i]!=firstmin&& a[i]<secondmin){
                secondmin=a[i];
            }
        }
    }
    System.out.println(firstmin);
    System.out.println(secondmin);
    }
}
