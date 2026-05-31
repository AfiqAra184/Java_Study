package Tutorial.JavaIfElse;

public class LogicalOperators {
    public static void main(String[] args){
        int a = 1, b = 2, c = 3;
        if ( a > b && c > a ){
            System.out.println("Both condition are true");
        }
        if ( a > b || c > a){
            System.out.println("Both condition are true");
        }
        if (!( a > b )){
            System.out.println("A is not greater than B");
        }

        boolean isLoggedIn = true, isAdmin = false;
        int securityLevel = 3;

        if (isLoggedIn && (isAdmin || securityLevel <=2)){
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }
    }
}
