
public class positive_nagetive {
    public static void main(String[] args) {
    //    Count *positive and negative numbers* in an array.
    int a[]={12,3,4,54,678,-3,-34,-52};
    int positive=0;
    int negative=0;
    for(int i=0;i<a.length;i++){
        if(a[i]>0){
            positive++;
        }else
        {
            negative++;
        }
    }
    System.out.println("positive number total "+positive);
    System.out.println("negative number total count "+negative);
    }
    
}
