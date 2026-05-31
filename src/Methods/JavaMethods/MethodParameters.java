package Methods.JavaMethods;

public class MethodParameters {
    //Parameters are specified after the
    //method name, inside the parentheses.
    //You can add as many parameters as
    //you want, just separate them with a comma.

    //Single parameter
    static void method1(String fName){
        System.out.println(fName + " Refsnes");
    }

    //multiple parameter
    static void method2(String fName, int age){
        System.out.println(fName + " is " + age);
    }

    //if else
    static void method3(int age){
        if (age<18){
            System.out.println("Access denied");
        } else {
            System.out.println("access granted");
        }
    }

    public static void main(String[] args){
        method1("Liam");
        method1("Jenny");
        method2("Liam", 5);
        method2("Anja", 31);
        method3(20);
    }
}
