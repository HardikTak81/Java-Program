class LargestNumber{
    void Compare(int a, int b, int c){
        if(a>b && a>c){
            System.out.println("Largest amoungs three number is :"+a);
        }else if(b>a && b>c){
            System.out.println("Largest amoungs three number is :"+b);
        }else{
            System.out.println("Largest amoungs three number is :"+c);
        }
    }
    public static void main(){
        LargestNumber obj =new LargestNumber();
        obj.Compare(20,-40,2);
    }
}