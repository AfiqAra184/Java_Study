package Methods.JavaMethods;

public class JavaReturn {
    //If you want the method to return a value,
    //you can use a primitive data type (such
    //as int, char, etc.) instead of void, and
    //use the return keyword inside the method
    static int method1(int x){
        return 5 + x;
    }

    static int method2(int x, int y){
        return x + y;
    }

    static String method3(String name){
        return "Hello " + name;
    }

    static int doubleGame(int x){
        return x * 2;
    }

    public static void main(String[] args){
        System.out.println(method1(3));
        System.out.println(method2(5, 3));

        int z = method2(5, 3);
        System.out.println(z);

        for (int i=1;i<=5;i++){
            System.out.println("Double of " + i + " is " + doubleGame(i));
        }

        System.out.println(method3("Nate"));
    }
}
