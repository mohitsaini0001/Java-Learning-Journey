import java.util.*;
public class JavaBasics{ 
    public static void main(String[] args) {
        System.out.println("****");
        System.out.println("***");
        System.out.println("**");
        System.out.println("*");

     //code to calculate sum
     
        int a = 10;
        int b = 20;

        int sum = a + b;
        System.out.println(sum);

        //taking input from user

       // Scanner sc = new Scanner(System.in);
        //int d = sc.nextInt();
       // int f = sc.nextInt();
        //int add = d + f; // use inputs from user
       // System.out.println(add);
        //sc.close();

// product of two number using input from user

/* Scanner sc2 = new Scanner(System.in);
int g = sc2.nextInt();
int h = sc2.nextInt();
int product = g * h; // input from user
System.out.println(product);
sc2.close();
*/ 

// calculating area of circle


Scanner sc = new Scanner(System.in) ;  
    float rad = sc.nextFloat();
    float area =  3.14f * rad * rad;
    System.out.println(area);
sc.close();
    }

}
