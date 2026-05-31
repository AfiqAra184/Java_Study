package Tutorial.JavaForLoop;

public class ForLoopTest {
    public static void main(String[] args){
        //Print even values between 0 and 10
        for (int i = 0; i<=10; i++){
            if(i%2==0)
                System.out.println(i);
        }
        //Answer:
        for (int i = 0; i <= 10; i = i + 2) {
            System.out.println(i);
        }
        //Prints the multiplication table for a specified number
        int n = 3;
        for (int i=0;i<=12;i++){
            System.out.println(n + " times " + i + " equals " + (n*i));
        }

        //Calculate the factorial of a given number
        n = 5;
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println("Factorial of " + n + " is " + fact);
    }
}
