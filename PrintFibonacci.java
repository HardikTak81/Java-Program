class PrintFibonacci{
    public static void main(String[] s){
        int a=0 ;
        int b=1;
        for(int i=0;i<10 ;i++){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
    }
}