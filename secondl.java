public class secondl {
    public static void main(String []args){
        int a[]={12,34,5677,456,765};
        int second=0;
        int first=0;
        int third=0;

        int max=0;
        for(int i=0;i<a.length;i++){

            if(a[i]>max){
                max=a[i];
                first=max;
            }else{
                if(max>a[i]){
                    max=a[i];
                    second=max;
                }else{
                    if(max>a[i]){
                        max=a[i];
                        third=max;
                    }
                }
            }
        }
        
        System.out.println(first);
        System.out.print(second);
        System.out.println(third);
    }
    
}
