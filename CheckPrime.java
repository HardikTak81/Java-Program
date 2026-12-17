import java.util.Scanner;
class CheckPrime{
    void Check(int num){
        if (num <= 1) {
            System.out.println("Not Prime");
            return;
        }
        int count =0;
        for(int i=2;i<num/2;i++){
            if(num%i==0){
                System.out.println("Not Prime");
                return ;
            }
        }
        System.out.println("Prime");
    }
    public static void main(String[] s){
        CheckPrime obj= new CheckPrime();
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number :");
        int num=sc.nextInt();
        obj.Check(num);
        sc.close();
    }
}