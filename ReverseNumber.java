import java.util.Scanner;
class ReverseNumber{
    void Reverse(int num){
        int rev=0;
        while(num!=0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
        }
        System.out.println("Reversed number:"+rev);
    }
    public static void main(String[] s){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number :");
        int num=sc.nextInt();
        ReverseNumber obj=new ReverseNumber();
        obj.Reverse(num);
        sc.close();
    }
}