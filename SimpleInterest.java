import java.util.Scanner;

class SimpleInterest{
    void Calculate(int p, float r, float t){
        double  si=(p*r*t)/100;
        System.out.println("Calculated Simple Interest is :"+si);
    }
    public static void main(String[] s){
        SimpleInterest obj=new SimpleInterest();
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Principal amount: ");
        int p= sc.nextInt();
        System.out.print("Enter Interest rate: ");
        float r=sc.nextFloat();
        System.out.print("Enter Time: ");
        float t=sc.nextFloat();
        obj.Calculate(p,r,t);
        sc.close();
    } 
}