import java.util.Scanner;
class OddOrEven{
    void Find(int num){
        if(num%2==0){
            System.out.println("Given number is Even");
        }else{
            System.out.println("Given number is Odd");
        }
    }
    public static void main(String[] s){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number :");
        int num=sc.nextInt();
        OddOrEven obj= new OddOrEven();
        obj.Find(num);
        sc.close();
    }
}