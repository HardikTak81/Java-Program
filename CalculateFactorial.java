import java.util.Scanner;
class CalculateFactorial{
    void Factorial(int num){
        int fact=1;
        for(int i=num;i>0;i--){
            fact=fact*i;
        }
        System.out.println("Factorial of given number is :"+fact);
    }
    public static void main(String[] s){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number :");
        int num=sc.nextInt();
        CalculateFactorial obj=new CalculateFactorial();
        obj.Factorial(num);
        sc.close();
    }
}