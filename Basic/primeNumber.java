
public class primeNumber {
    public static void main(String[] args) { 
        int number=20;
        int count=0;
        for(int i=1;i<=number;i++){
if(number%i==0){
count++;
}
        }
        if(count==2){
            System.out.println("it is prime number "+number);
        }else{
System.out.println("it is not prim number ");
        }
    }

    
}
