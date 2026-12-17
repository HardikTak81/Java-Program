import java.util.Scanner;
class TempratureConvert{
    void Convert(float temp){
        double f=(temp * 1.8)+32;
        System.out.println("Temprature in Fahrenheit is :"+ f+"F");
    }
    public static void main(String[] s){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Temprature in Celsius :");
        float temp=sc.nextFloat();
        TempratureConvert obj=new TempratureConvert();
        obj.Convert(temp);
        sc.close();
    }
}