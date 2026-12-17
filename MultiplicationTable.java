import java.util.Scanner;
class MultiplicationTable{
    void table(int num){
        for(int i=1;i<=10;i++){
            System.out.println(num+" x "+i+" = "+num*i);
        }
    }
    public static void main(String[] s){
        Scanner sc=new Scanner(System.in);
        MultiplicationTable obj=new MultiplicationTable();
        System.out.print("Enter Number:");
        int num=sc.nextInt();
        obj.table(num);
        sc.close();
    }

}