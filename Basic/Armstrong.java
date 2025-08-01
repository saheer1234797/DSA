import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        System.out.println("ENter the Armstrong number for chaking");
        Scanner sc=new Scanner(System.in);
    int number=sc.nextInt();
    int legnth=0;
    int t1=number;
    while(t1!=0){
        t1=t1/10;
        legnth=legnth+1;

    }
int t2=number;
int rem;

int sum=0;
while(t2!=0){
    rem=t2%10;
    int multi=1;
    for(int i=1;i<=legnth;i++){
        multi=multi*rem;

    }
    sum=sum+multi;
    t2=t2/10;

}
if(sum==number){
    System.out.println("it is armstring number "+sum);
}else{
    System.out.println("It is not armstrong number "+sum);
}


    }
    
}
