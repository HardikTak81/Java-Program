class SwapTwoNumber{
    void Swap(int a, int b){
        int c=a;
        a=b;
        b=c;
        System.out.println("After swap: a="+a + " b="+b);
    }

    public static void main(String[] s){
        SwapTwoNumber obj=new SwapTwoNumber();
        int a=10;
        int b=20;
        System.out.println("Before swap: a="+a+" b="+b);
        obj.Swap(a,b);
        // System.out.println("After swap: a="+a + " b="+b);
    }
}