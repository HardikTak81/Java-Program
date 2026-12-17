import java.util.Scanner;

class CheckLeapYear{
    void CheckLeap(int year){
        if(year%4==0){
            if(year%100==0){
                if(year%400==0){
                    System.out.println("Leap Year");
                }else{
                    System.out.println("Not Leap Year");
                }
            }else{
                System.out.println("Leap Year");
            }
        }else{
            System.out.println("Not Leap Year");
        }
    }
    public static void main(String[] s){
        Scanner sc=new Scanner(System.in);
        CheckLeapYear obj=new CheckLeapYear();
        System.out.print("Enter year to check Leap or not :");
        int year=sc.nextInt();
        obj.CheckLeap(year);
        sc.close();
    }
}