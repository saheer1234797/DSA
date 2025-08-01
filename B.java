
import java.util.Scanner;

public  class  B{
    public static void main(String[] args) {
        System.out.println("Enter the number ");
        Scanner obj=new Scanner(System.in);
        int no=obj.nextInt();
        int t1=no;
        int length=0;
        while(t1!=0){
            t1=t1/10;
            length=length+1;
        }
        int t2=no;
        int rem;
        int arm=0;
        while(t2!=0){
            rem=t2%10;
            int multi=1;
            for(int i=1;i<=length;i++){
             multi=multi*rem;

            }
            t2=t2/10;
            arm=arm+multi;
        }
        if(arm==no){
            System.out.println("It is armstrong number "+arm);
        }else
        {
        System.out.println("not armstriogn unumber "+arm);
        }

    }
}
